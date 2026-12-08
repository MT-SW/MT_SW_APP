/* APP_START is given on the link line: 0x26000 for SoftDevice S140 6.1.1, 0x27000 for 7.3.0. */
ENTRY(Reset_Handler)
SECTIONS
{
  . = APP_START;
  .text : { KEEP(*(.vectors)) *(.text*) *(.rodata*) }
  /DISCARD/ : { *(.ARM.exidx*) *(.comment) }
  _stack_top = 0x20040000;
}
