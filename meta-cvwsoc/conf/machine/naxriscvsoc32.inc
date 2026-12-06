#@TYPE: Machine
#@NAME: CVWSoC NaxRiscv RV32 base include

require conf/machine/naxriscvsoc.inc

MACHINEOVERRIDES:append = ":naxriscvsoc32"
MACHINEOVERRIDES:append = ":cvwsoc32"
TUNE_FEATURES = "rv 32 i m a f d c zicsr zifencei"
DEFAULTTUNE = "riscv32"

UBOOT_ENTRYPOINT:riscv32 = "0x80200000"

CVWSOC_CPU = "naxrv32"
