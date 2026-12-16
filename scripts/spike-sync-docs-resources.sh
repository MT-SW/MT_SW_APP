#!/usr/bin/env bash
# Links docs/en pages and docs/assets/screenshots into feature/docs/composeResources/files/docs, file by file.
# The Toolchain reads compose resources only from `<module>/composeResources` (a plugin cannot add a directory, and a
# directory link is not followed), so the links are committed and a plain ./kotlin build needs no pre-step.
# English pages, screenshots and the Crowdin translations that are under half English (scripts/docs/english_share.py).
# usage: scripts/spike-sync-docs-resources.sh [--check]   (rerun after a page, translation or screenshot changes)
set -euo pipefail
root=$(cd "$(dirname "$0")/.." && pwd)
res="$root/feature/docs/composeResources"
want=$(mktemp)
trap 'rm -f "$want"' EXIT

emit() { # <source dir> <find args...>: prints "<link path under files/docs>|<source file>"
  local base=$1 dest=$2; shift 2
  (cd "$base" && find "$@" -type f -print | sort) | while read -r f; do
    f=${f#./}
    printf '%s|%s\n' "$res/files/docs/$dest${f}" "$base/$f"
  done
}
translations() { # "<link>|<source>" for each translated user page, as scripts/docs/english_share.py decides
  python3 -I - "$root" "$res" <<'PY'
import os, sys
root, res = sys.argv[1], sys.argv[2]
sys.path.insert(0, os.path.join(root, "scripts", "docs"))
from english_share import is_translated
def read(path):
    return open(path, encoding="utf-8").read() if os.path.isfile(path) else None
docs = os.path.join(root, "docs")
for loc in sorted(os.listdir(docs)):
    user = os.path.join(docs, loc, "user")
    if loc == "en" or loc.startswith(("_", ".")) or loc == "assets" or not os.path.isdir(user):
        continue
    for dp, _, fs in os.walk(user):
        for f in sorted(fs):
            if not f.endswith(".md"):
                continue
            path = os.path.join(dp, f)
            rel = os.path.relpath(path, os.path.join(docs, loc))
            if is_translated(read(path), read(os.path.join(docs, "en", rel))):
                print(f"{res}/files/{loc}/docs/{rel}|{path}")
PY
}
{
  emit "$root/docs/en" "" user developer -name '*.md'
  emit "$root/docs/assets/screenshots" "assets/screenshots/" . -name '*.png'
  translations
  # MT_SW: the assistant's knowledge (change list, short READMEs of the other repositories, knowledge base).
  printf '%s|%s\n' "$res/files/knowledge/CHANGELOG.md" "$root/CHANGELOG.md"
  (cd "$root/knowledge" && find . -maxdepth 1 -name '*.md' | sort) | while read -r f; do
    printf '%s|%s\n' "$res/files/knowledge/${f#./}" "$root/knowledge/${f#./}"
  done
  emit "$root/knowledge/base" "../knowledge/base/" . -name '*.md'
} >"$want"
sed -i.bak "s#/files/docs/\.\./#/files/#" "$want" && rm -f "$want.bak"

rel() { python3 -c 'import os,sys; print(os.path.relpath(sys.argv[1], os.path.dirname(sys.argv[2])))' "$1" "$2"; }

if [ "${1:-}" = "--check" ]; then
  have=$(mktemp); trap 'rm -f "$want" "$have"' EXIT
  [ -d "$res" ] && find "$res" -type l -print | sort >"$have" || : >"$have"
  cut -d'|' -f1 "$want" | sort | diff -q - "$have" >/dev/null || { echo "feature/docs/composeResources is stale: run scripts/spike-sync-docs-resources.sh" >&2; exit 1; }
  while IFS='|' read -r link src; do
    [ "$(readlink "$link")" = "$(rel "$src" "$link")" ] || { echo "stale link: $link" >&2; exit 1; }
  done <"$want"
  exit 0
fi

rm -rf "$res"
while IFS='|' read -r link src; do
  mkdir -p "$(dirname "$link")"
  ln -s "$(rel "$src" "$link")" "$link"
done <"$want"

# MT_SW: generated (not linked) files the assistant reads.
python3 -I - "$root" "$res" <<'PY'
import os, re, sys
root, res = sys.argv[1], sys.argv[2]
base = os.path.join(root, "knowledge", "base")
names = sorted(os.path.relpath(os.path.join(d, f), base) for d, _, fs in os.walk(base) for f in fs if f.endswith(".md"))
os.makedirs(os.path.join(res, "files", "knowledge", "base"), exist_ok=True)
open(os.path.join(res, "files", "knowledge", "base", "index.txt"), "w").write("\n".join(names))
keep = re.compile(r'name="(ai_[^"]*|assistant_[^"]*|schema_[^"]*|node_color_[^"]*|dictation_[^"]*|bottom_nav_settings|lora|device|display|bluetooth|network|position|power|mqtt|telemetry|mt_sw_features_title|clean_node_database_title|filter_settings|debug_panel|about|help_and_documentation|nodes|map|messages|channels|connections|firmware|discovery_local_mesh|quick_chat|ui_scale|auto_load_chat_images|import_menu_in_top_bar|theme|preferences_language|log_retention_days|translator_title)"')
os.makedirs(os.path.join(res, "files", "assistant"), exist_ok=True)
for folder, lang in (("values", "en"), ("values-pl", "pl")):
    with open(os.path.join(root, "core", "resources", "composeResources", folder, "strings.xml"), encoding="utf-8") as src:
        lines = [l if keep.search(l) or re.match(r"\s*(<\?xml|</?resources)", l) else "\n" for l in src]
    open(os.path.join(res, "files", "assistant", f"strings-{lang}.xml"), "w", encoding="utf-8").writelines(lines)
PY
