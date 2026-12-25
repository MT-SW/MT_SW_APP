# Dołączany przez skrypty z menu: cały wynik trafia też do build/logs/<nazwa>.log, a gdy coś nie przejdzie,
# na dole są wypisane same błędy. / Sourced by the menu scripts: a log, and the errors alone at the end.
# Użycie (w katalogu repozytorium): . scripts/bledy-na-dole.sh nazwa
mkdir -p build/logs
MTSW_LOG="$PWD/build/logs/$1.log"
MTSW_LISTA="$PWD/scripts/lista-bledow.py"
exec > >(tee "$MTSW_LOG") 2>&1

bledy_na_dole() {
  local kod=${1:-$?}
  [ "$kod" -eq 0 ] && return 0
  sleep 2 # tee dopisuje log z małym opóźnieniem
  python3 "$MTSW_LISTA" "$MTSW_LOG"
  echo; echo "BŁĄD: nie przeszło (cały wynik: $MTSW_LOG)"
}
trap bledy_na_dole EXIT
