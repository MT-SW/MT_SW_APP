#!/usr/bin/env python3
"""Sprawdza po migracji z oryginału, czy nic nie zostało urwane w połowie.

Użycie:  python3 scripts/check-migration.py przed-migracja-RRRR-MM-DD
Argument to tag założony przed scaleniem. Niczego nie buduje i nie zmienia.
"""
import glob
import os
import re
import subprocess
import sys
import tempfile

UPSTREAM = "oryginal/main"


def git(*args):
    return subprocess.run(["git", *args], capture_output=True, text=True, errors="replace").stdout


def read(path):
    with open(path, errors="replace") as f:
        return f.read()


def code_only(text):
    text = re.sub(r"^import .*$", "", text, flags=re.M)
    text = re.sub(r"/\*.*?\*/", "", text, flags=re.S)
    text = re.sub(r"//.*", "", text)
    return re.sub(r'"(\\.|[^"\\\n])*"', '""', text)


def main():
    if len(sys.argv) != 2:
        sys.exit(__doc__)
    before = sys.argv[1]
    base = git("merge-base", before, UPSTREAM).strip()
    if not base:
        sys.exit("Nie znaleziono wspólnej bazy. Zły tag?")

    conflicts, imports, optins, strings = [], [], [], []
    with tempfile.TemporaryDirectory() as tmp:
        for path in git("diff", "--name-only", base, UPSTREAM).split("\n"):
            code = path.endswith((".kt", ".swift", ".yaml", ".yml", ".toml", ".py", ".sh", ".java"))
            if not code or not os.path.exists(path):
                continue
            ours, old, new = (git("show", f"{rev}:{path}") for rev in (before, base, UPSTREAM))
            if not (ours and old and new):
                continue
            for name, text in (("o", ours), ("b", old), ("u", new)):
                with open(os.path.join(tmp, name), "w") as f:
                    f.write(text)
            count = subprocess.run(
                ["git", "merge-file", "-p", *(os.path.join(tmp, n) for n in "obu")],
                capture_output=True,
            ).returncode
            if 0 < count < 128:
                conflicts.append((count, path))

    for path in git("diff", "--name-only", before).split("\n"):
        if not path.endswith(".kt") or not os.path.exists(path):
            continue
        current = read(path)
        body = code_only(current)
        have = re.findall(r"^import (\S+)", current, re.M)
        short = {i.split(".")[-1] for i in have}
        old = git("show", f"{before}:{path}")
        new = git("show", f"{UPSTREAM}:{path}")
        for imp in sorted(set(re.findall(r"^import (\S+)", old + "\n" + new, re.M)) - set(have)):
            name = imp.split(".")[-1]
            if name not in short and re.search(rf"\b{re.escape(name)}\b", body):
                imports.append(f"{path}: {imp}")
        a, b = (len(re.findall(r"@(?:file:)?OptIn", t)) for t in (old, current))
        if b < a:
            optins.append(f"{path}: {a} -> {b}")

    keys = set()
    for xml in glob.glob("**/composeResources/values/*.xml", recursive=True):
        keys.update(re.findall(r'<(?:string|plurals|string-array) name="([^"]+)"', read(xml)))
    for line in git("grep", "-oE", r"Res\.(string|plurals)\.[A-Za-z0-9_]+", "--", "*.kt").split("\n"):
        if line and line.split(".")[-1] not in keys:
            strings.append(line)

    print(f"Baza: {base[:10]}")
    print(f"\n1. Konflikty w kodzie do przejrzenia RĘCZNIE: {sum(c for c, _ in conflicts)} w {len(conflicts)} plikach")
    for count, path in sorted(conflicts, reverse=True):
        print(f"   {count}  {path}")
    for title, items in (
        ("2. Importy, które zniknęły, a nazwa jest nadal w pliku", imports),
        ("3. Mniej @OptIn niż przed migracją", optins),
        ("4. Teksty używane w kodzie, których nie ma", strings),
    ):
        print(f"\n{title}: {len(items)}")
        for item in items:
            print(f"   {item}")
    print("\nPozycje 2-4 to podejrzenia: każdą sprawdź w pliku. Brak wyników nie zastępuje testBuild.")


if __name__ == "__main__":
    main()
