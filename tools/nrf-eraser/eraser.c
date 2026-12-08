/*
 * Copyright (c) 2026 MT_SW
 * SPDX-License-Identifier: GPL-3.0-or-later
 *
 * MT_SW nRF52840 eraser. Flashed over Bluetooth as an ordinary application: it erases the user data
 * pages (settings, channels, keys, node list, pairings) and restarts into the Bluetooth update mode.
 * The MBR, SoftDevice, bootloader and UICR are never written.
 */
#include <stdint.h>

#define REG(address) (*(volatile uint32_t *)(address))

#define FICR_INFO_PART REG(0x10000100u)
#define UICR_BOOTLOADER REG(0x10001014u)
#define POWER_GPREGRET REG(0x4000051Cu)
#define WDT_RUNSTATUS REG(0x40010400u)
#define WDT_RR(n) REG(0x40010600u + 4u * (n))
#define NVMC_READY REG(0x4001E400u)
#define NVMC_CONFIG REG(0x4001E504u)
#define NVMC_ERASEPAGE REG(0x4001E508u)
#define SCB_AIRCR REG(0xE000ED0Cu)

#define PART_NRF52840 0x52840u
#define BOOTLOADER_START 0xF4000u
/* 40 KB the bootloader keeps for application data: node store 0xEA000, file system 0xED000. */
#define USER_DATA_START 0xEA000u
#define PAGE_SIZE 0x1000u
#define DFU_MAGIC_OTA_RESET 0xA8u
#define WDT_RELOAD 0x6E524635u
#define AIRCR_SYSRESET 0x05FA0004u

/* A watchdog started by the previous firmware keeps running through a soft reset. */
static void feed_watchdog(void)
{
    if (WDT_RUNSTATUS) {
        for (uint32_t n = 0; n < 8; n++) WDT_RR(n) = WDT_RELOAD;
    }
}

static void wait_ready(void)
{
    while (!NVMC_READY) feed_watchdog();
}

__attribute__((noreturn)) static void restart_into_update_mode(void)
{
    POWER_GPREGRET = DFU_MAGIC_OTA_RESET;
    __asm volatile("dsb");
    SCB_AIRCR = AIRCR_SYSRESET;
    __asm volatile("dsb");
    for (;;) {
    }
}

__attribute__((noreturn)) void Reset_Handler(void)
{
    __asm volatile("cpsid i");
    /* Any other chip or layout is left untouched. */
    if (FICR_INFO_PART == PART_NRF52840 && UICR_BOOTLOADER == BOOTLOADER_START) {
        for (uint32_t page = USER_DATA_START; page < BOOTLOADER_START; page += PAGE_SIZE) {
            feed_watchdog();
            wait_ready();
            NVMC_CONFIG = 2u; /* erase enabled */
            wait_ready();
            NVMC_ERASEPAGE = page;
            wait_ready();
        }
        NVMC_CONFIG = 0u;
        wait_ready();
    }
    restart_into_update_mode();
}

/* Whatever goes wrong ends in the update mode too. */
void Fault_Handler(void)
{
    restart_into_update_mode();
}

extern uint32_t _stack_top;

__attribute__((section(".vectors"), used)) static void *const vectors[16] = {
    &_stack_top,   Reset_Handler, Fault_Handler, Fault_Handler, Fault_Handler, Fault_Handler, Fault_Handler, 0,
    0,             0,             0,             Fault_Handler, Fault_Handler, 0,             Fault_Handler,
    Fault_Handler,
};
