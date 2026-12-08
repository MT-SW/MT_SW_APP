#!/bin/sh
# Builds the eraser images the app carries. Needs clang, lld, llvm-objcopy, unzip and adafruit-nrfutil.
set -e
cd "$(dirname "$0")"
OUT=../../core/resources/src/commonMain/composeResources/files/nrf_eraser
TMP=$(mktemp -d)
mkdir -p "$OUT"
for variant in "v6 0x26000 0x00B6" "v7 0x27000 0x0123"; do
    set -- $variant
    clang --target=thumbv7em-none-eabi -mcpu=cortex-m4 -mthumb -ffreestanding -fno-builtin \
        -fno-unwind-tables -Os -Wall -Wextra -c eraser.c -o "$TMP/$1.o"
    ld.lld -T eraser.ld --defsym=APP_START=$2 "$TMP/$1.o" -o "$TMP/$1.elf"
    llvm-objcopy -O binary "$TMP/$1.elf" "$TMP/s140_$1.bin"
    adafruit-nrfutil dfu genpkg --dev-type 0x0052 --sd-req $3 --application "$TMP/s140_$1.bin" "$TMP/$1.zip"
    unzip -o -q "$TMP/$1.zip" "s140_$1.bin" "s140_$1.dat" -d "$OUT"
done
