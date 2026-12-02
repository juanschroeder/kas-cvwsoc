#@TYPE: Machine
#@NAME: Core-V Wally SoC 32-bit base include
#@SOC: Core-V Wally SoC 32-bits
#@DESCRIPTION: Machine configuration for the 32-bit core

require conf/machine/vexriscvsoc.inc


#MACHINEOVERRIDES:append = ":vexriscvsoc32"
MACHINEOVERRIDES:append = ":vexriscvminsoc32"
MACHINEOVERRIDES:append = ":cvwsoc32"
TUNE_FEATURES = "rv 32 i m a zicsr zifencei"
DEFAULTTUNE = "riscv32"

UBOOT_ENTRYPOINT:riscv32 = "0x80200000"

CVWSOC_CPU = "vexminrv32"