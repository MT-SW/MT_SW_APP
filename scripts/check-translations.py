#!/usr/bin/env python3
"""Checks one translation of the app and moves missing texts out to translators and back.

    python3 scripts/check-translations.py de                  # report; exit 1 on errors
    python3 scripts/check-translations.py de --export DIR     # write batches of texts to translate
    python3 scripts/check-translations.py de --import DIR     # put the translated batches into the XML files

Texts to translate are the missing ones and those whose English wording we changed relative to the
original app (--base commit). Missing texts go to values-<lang>/strings_mtsw.xml so that migrations
from the original do not conflict; changed texts that already have a translation are replaced in place.
Batch lines are `ID|||English|||Polish` (Polish is context only); answers are `ID|||translation`.
"""
import argparse
import glob
import json
import re
import subprocess
import sys
import xml.etree.ElementTree as ET
from collections import Counter
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
BASE_GLOBS = ("**/src/*/composeResources/values/*.xml", "**/src/*/res/values/*.xml")
MTSW_FILE = "strings_mtsw.xml"
ENTRY = re.compile(r'<(string|plurals)\s+name="([^"]+)"([^>]*?)(?:/>|>(.*?)</\1>)', re.S)
ITEM = re.compile(r'<item\s+quantity="(\w+)"[^>]*>(.*?)</item>', re.S)
PLACEHOLDER = re.compile(r"%(?:\d+\$)?[-0-9.]*[sdf]|%%")
BATCH_ITEMS, BATCH_CHARS = 150, 9000


def entries(path):
    """name (plurals: name#quantity) -> raw XML text of every translatable entry."""
    text = re.sub(r"<!--.*?-->", "", path.read_text(encoding="utf-8-sig"), flags=re.S)
    out = {}
    for kind, name, attrs, body in ENTRY.findall(text):
        if 'translatable="false"' in attrs:
            continue
        if kind == "string":
            out[name] = body
        else:
            for quantity, item in ITEM.findall(body):
                out[f"{name}#{quantity}"] = item
    return out


def lang_dir(base_file, lang):
    return base_file.parent.with_name(f"values-{lang}")


def translations(base_file, lang):
    """name -> (file, text) over all files of one language next to base_file, plus duplicated names."""
    found, doubled = {}, []
    for path in sorted(lang_dir(base_file, lang).glob("*.xml")):
        for name, value in entries(path).items():
            if name in found:
                doubled.append(name)
            found[name] = (path, value)
    return found, doubled


def original(base_file, commit):
    shown = subprocess.run(
        ["git", "show", f"{commit}:{base_file.relative_to(ROOT).as_posix()}"],
        cwd=ROOT, capture_output=True, text=True,
    )
    if shown.returncode:
        return {}
    tmp = type("T", (), {"read_text": lambda self, **_: shown.stdout.lstrip("﻿")})()
    return entries(tmp)


def base_files():
    seen = set()
    for pattern in BASE_GLOBS:
        for name in glob.glob(str(ROOT / pattern), recursive=True):
            path = Path(name)
            if any(part.startswith(".") or part == "build" for part in path.relative_to(ROOT).parts):
                continue
            if entries(path):
                seen.add(path)
    # one entry per values directory and file, in a stable order
    return sorted(seen)


def same(a, b):
    return " ".join(a.split()) == " ".join(b.split())


def collect(lang, commit):
    """(base file, name, english, polish, 'missing' | 'changed') for everything to translate."""
    todo = []
    for base in base_files():
        german, _ = translations(base, lang)
        polish, _ = translations(base, "pl")
        upstream = original(base, commit)
        for name, english in entries(base).items():
            if not english.strip():
                continue
            changed = name in upstream and not same(upstream[name], english)
            if name not in german:
                todo.append((base, name, english, polish.get(name, (None, ""))[1], "missing"))
            elif changed and german[name][0].name != MTSW_FILE:
                todo.append((base, name, english, polish.get(name, (None, ""))[1], "changed"))
    return todo


def one_line(text):
    return " ".join(text.split("\n")).strip() if "\n" in text else text


def export(todo, out):
    out.mkdir(parents=True, exist_ok=True)
    index, batches, batch, size = {}, [], [], 0
    for number, (base, name, english, polish, kind) in enumerate(todo, 1):
        english, polish = one_line(english), one_line(polish)
        context = polish if len(english) < 200 else ""
        line = f"{number}|||{english}|||{context}"
        if batch and (len(batch) >= BATCH_ITEMS or size + len(line) > BATCH_CHARS):
            batches.append(batch)
            batch, size = [], 0
        batch.append(line)
        size += len(line)
        index[number] = [base.relative_to(ROOT).as_posix(), name, english, kind]
    batches.append(batch)
    for i, lines in enumerate(batches, 1):
        (out / f"in_{i:02d}.txt").write_text("\n".join(lines) + "\n", encoding="utf-8")
    (out / "index.json").write_text(json.dumps(index, ensure_ascii=False), encoding="utf-8")
    print(f"{len(todo)} texts in {len(batches)} batches in {out}")


def clean(text, android):
    text = re.sub(r"(?<!\\)\\(['\"])", r"\1", text.strip())
    text = re.sub(r"&(?!(?:[a-zA-Z]+|#\d+|#x[0-9a-fA-F]+);)", "&amp;", text)
    text = re.sub(r"<(?!/?[a-zA-Z!\[])", "&lt;", text)
    if android:
        text = re.sub(r"(['\"])", r"\\\1", text)
    return text


def problems_of(english, translated):
    found = []
    if not translated.strip():
        found.append("empty")
    if Counter(PLACEHOLDER.findall(english)) != Counter(PLACEHOLDER.findall(translated)):
        found.append("placeholders differ")
    if english.count("\\n") != translated.count("\\n"):
        found.append("number of \\n differs")
    if "Meshtastic" in translated and "Meshtastic" not in english:
        found.append("says Meshtastic where English does not")
    try:
        ET.fromstring(f"<s>{translated}</s>")
    except ET.ParseError:
        found.append("broken XML")
    return found


def element(items):
    """XML lines for {name or name#quantity: text}."""
    lines, plurals = [], {}
    for name, value in items.items():
        if "#" in name:
            key, quantity = name.split("#")
            plurals.setdefault(key, []).append((quantity, value))
        else:
            lines.append((name, f'    <string name="{name}">{value}</string>'))
    for key, forms in plurals.items():
        body = "".join(f'\n        <item quantity="{q}">{v}</item>' for q, v in forms)
        lines.append((key, f'    <plurals name="{key}">{body}\n    </plurals>'))
    return [line for _, line in sorted(lines)]


def import_batches(lang, out):
    index = json.loads((out / "index.json").read_text(encoding="utf-8"))
    answers = {}
    for path in sorted(out.glob("out_*.txt")):
        for line in path.read_text(encoding="utf-8").splitlines():
            parts = line.split("|||")
            if len(parts) >= 2 and parts[0].strip() in index:
                answers[parts[0].strip()] = parts[1]
    missing, changed, bad = {}, {}, []
    for number, (rel, name, english, kind) in index.items():
        if number not in answers:
            bad.append((number, name, ["not translated"]))
            continue
        base = ROOT / rel
        value = clean(answers[number], "/res/" in rel)
        found = problems_of(english, value)
        if found:
            bad.append((number, name, found))
        elif kind == "missing":
            missing.setdefault(base, {})[name] = value
        else:
            changed.setdefault(base, {})[name] = value

    for base, items in changed.items():
        current, _ = translations(base, lang)
        for name, value in items.items():
            path = current[name][0]
            text = path.read_text(encoding="utf-8")
            key, _, quantity = name.partition("#")
            if quantity:
                pattern = rf'(<plurals\s+name="{key}"[^>]*>(?:(?!</plurals>).)*?<item\s+quantity="{quantity}"[^>]*>).*?(</item>)'
            else:
                pattern = rf'(<string\s+name="{key}"(?:\s[^>]*)?>).*?(</string>)'
            text = re.sub(pattern, lambda m: m[1] + value + m[2], text, count=1, flags=re.S)
            path.write_text(text, encoding="utf-8")

    # one strings_mtsw.xml per values directory, shared by all base files next to it
    targets = {}
    for base, items in missing.items():
        targets.setdefault(lang_dir(base, lang) / MTSW_FILE, {}).update(items)
    for path, items in targets.items():
        path.parent.mkdir(exist_ok=True)
        merged = entries(path) if path.exists() else {}
        merged.update(items)
        head = (
            '<?xml version="1.0" encoding="utf-8"?>\n'
            "<!--\n  SPDX-License-Identifier: GPL-3.0-or-later\n"
            "  MT_SW translations (largely machine made). Kept apart from the files of the original app.\n"
            "  Check with: python3 scripts/check-translations.py\n-->\n<resources>\n"
        )
        path.write_text(head + "\n".join(element(merged)) + "\n</resources>\n", encoding="utf-8")

    print(f"added {sum(map(len, missing.values()))}, replaced {sum(map(len, changed.values()))}, rejected {len(bad)}")
    (out / "bad.json").write_text(json.dumps(bad, ensure_ascii=False), encoding="utf-8")
    for row in bad[:60]:
        print("  ", *row)


def check(lang, commit):
    errors, total, absent = [], 0, 0
    for base in base_files():
        german, doubled = translations(base, lang)
        english = entries(base)
        errors += [f"{base.parent}: {n}: defined twice" for n in doubled]
        for path in sorted(lang_dir(base, lang).glob("*.xml")):
            try:
                ET.parse(path)
            except ET.ParseError as error:
                errors.append(f"{path}: broken XML: {error}")
            if "/composeResources/" in path.as_posix() and path.name == MTSW_FILE:
                if re.search(r"(?<!\\)\\['\"]", path.read_text(encoding="utf-8")):
                    errors.append(f"{path}: needless backslash before a quote")
        for name, value in english.items():
            total += 1
            if not value.strip():
                continue
            if name not in german:
                absent += 1
                errors.append(f"{base.relative_to(ROOT)}: {name}: missing")
            else:
                found = problems_of(value, german[name][1])
                # "1 hop" may need the number in other languages (Russian "one" also covers 21, 31...)
                if name.endswith("#one") and not PLACEHOLDER.findall(value):
                    found = [p for p in found if p != "placeholders differ"]
                errors += [f"{base.relative_to(ROOT)}: {name}: {p}" for p in found]
    # names in strings_mtsw.xml that no base file next to it knows any more
    for folder in {b.parent for b in base_files()}:
        path = folder.with_name(f"values-{lang}") / MTSW_FILE
        if path.exists():
            known = set()
            for base in folder.glob("*.xml"):
                known |= set(entries(base))
            # a language may need more plural forms than English (Czech: few, many), so compare plurals by name
            keys = {k.split("#")[0] for k in known}
            errors += [f"{path.relative_to(ROOT)}: {n}: not in English any more" for n in entries(path) if n.split("#")[0] not in keys]
    errors = sorted(set(errors))
    print(f"{lang}: {total} texts, {absent} missing, {len(errors)} problems")
    for line in errors[:80]:
        print("  ", line)
    return 1 if errors else 0


def main():
    parser = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    parser.add_argument("lang")
    parser.add_argument("--export", type=Path)
    parser.add_argument("--import", dest="load", type=Path)
    parser.add_argument("--base", default="7b6c3dd16b", help="last merged commit of the original app")
    args = parser.parse_args()
    if args.export:
        export(collect(args.lang, args.base), args.export)
    elif args.load:
        import_batches(args.lang, args.load)
    else:
        sys.exit(check(args.lang, args.base))


if __name__ == "__main__":
    main()
