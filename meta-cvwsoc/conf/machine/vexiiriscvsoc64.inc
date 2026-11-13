#@TYPE: Machine
#@NAME: CVWSoC VexiiRiscv RV64 base include
#@SOC: Core-V Wally SoC 64-bits
#@DESCRIPTION: Machine configuration for the 64-bit core

require conf/machine/vexiiriscvsoc.inc


MACHINEOVERRIDES:append = ":vexiiriscvsoc64"
MACHINEOVERRIDES:append = ":cvwsoc64"
TUNE_FEATURES = "rv 64 i m a f d c zicsr zifencei"
DEFAULTTUNE = "riscv64"

UBOOT_ENTRYPOINT:riscv64 = "0x80200000"

CVWSOC_CPU = "vexii"
