#@TYPE: Machine
#@NAME: CVWSoC NaxRiscv RV64 base include

require conf/machine/naxriscvsoc.inc

MACHINEOVERRIDES:append = ":naxriscvsoc64"
MACHINEOVERRIDES:append = ":cvwsoc64"
TUNE_FEATURES = "rv 64 i m a f d c zicsr zifencei"
DEFAULTTUNE = "riscv64"

UBOOT_ENTRYPOINT:riscv64 = "0x80200000"

CVWSOC_CPU = "nax"
