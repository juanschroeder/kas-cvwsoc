#@TYPE: Machine
#@NAME: CVWSoC VexiiRiscv RV32 base include
#@SOC: Core-V Wally SoC 32-bits
#@DESCRIPTION: Machine configuration for the 32-bit core

require conf/machine/vexiiriscvsoc.inc


MACHINEOVERRIDES:append = ":vexiiriscvsoc32"
MACHINEOVERRIDES:append = ":cvwsoc32"
# RV32GC / ilp32d baseline. Split A/C names and counters in the DTS do not
# require a separate compiler tune; see the CVWSoC Vexii integration README.
TUNE_FEATURES = "rv 32 i m a f d c zicsr zifencei"
DEFAULTTUNE = "riscv32"

UBOOT_ENTRYPOINT:riscv32 = "0x80200000"

CVWSOC_CPU = "vexiirv32"
