SUMMARY = "Shared CVWSoC device tree sources"
LICENSE = "CLOSED"

inherit deploy

S = "${UNPACKDIR}"

SRC_URI = " \
    file://cvwsoc.dtsi \
    file://cvwsoc-pmods.dtsi \
    file://cvwsoc-board-genesys2.dtsi \
    file://cvwsoc-board-nexysa7.dtsi \
    file://cvwsoc-board-ulx5m.dtsi \
    file://cvwsoc-board-virt.dtsi \
    file://cvwsoc-cpu-cva6.dtsi \
    file://cvwsoc-cpu-cva6rv32.dtsi \
    file://cvwsoc-cpu-vexrv32.dtsi \
    file://cvwsoc-cpu-vexminrv32.dtsi \
    file://cvwsoc-cpu-vexiirv32.dtsi \
    file://cvwsoc-cpu-vexii.dtsi \
    file://cvwsoc-cpu-nax.dtsi \
    file://cvwsoc-cpu-naxrv32.dtsi \
    file://cvwsoc-cpu-wally.dtsi \
    file://cvwsoc-cpu-wallyrv32.dtsi \
    file://cvwsoc-cva6-genesys2.dts \
    file://cvwsoc-cva6-nexysa7.dts \
    file://cvwsoc-cva6-virt.dts \
    file://cvwsoc-cva6rv32-genesys2.dts \
    file://cvwsoc-cva6rv32-nexysa7.dts \
    file://cvwsoc-cva6rv32-virt.dts \
    file://cvwsoc-cva6sp-genesys2.dts \
    file://cvwsoc-cva6sprv32-genesys2.dts \
    file://cvwsoc-cva6sprv32-nexysa7.dts \
    file://cvwsoc-vexrv32-genesys2.dts \
    file://cvwsoc-vexrv32-nexysa7.dts \
    file://cvwsoc-vexrv32-virt.dts \
    file://cvwsoc-vexminrv32-ulx5m.dts \
    file://cvwsoc-vexii-genesys2.dts \
    file://cvwsoc-vexii-nexysa7.dts \
    file://cvwsoc-vexii-virt.dts \
    file://cvwsoc-vexiirv32-genesys2.dts \
    file://cvwsoc-vexiirv32-nexysa7.dts \
    file://cvwsoc-vexiirv32-virt.dts \
    file://cvwsoc-nax-genesys2.dts \
    file://cvwsoc-nax-nexysa7.dts \
    file://cvwsoc-nax-virt.dts \
    file://cvwsoc-naxrv32-genesys2.dts \
    file://cvwsoc-naxrv32-nexysa7.dts \
    file://cvwsoc-naxrv32-virt.dts \
    file://cvwsoc-wally-genesys2.dts \
    file://cvwsoc-wally-genesys2xc7.dts \
    file://cvwsoc-wally-nexysa7.dts \
    file://cvwsoc-wally-virt.dts \
    file://cvwsoc-wallyrv32-genesys2.dts \
    file://cvwsoc-wallyrv32-nexysa7.dts \
    file://cvwsoc-wallyrv32-virt.dts \
    "

do_install() {
    install -d ${D}${datadir}/cvwsoc-dts
    install -m 0644 ${UNPACKDIR}/cvwsoc*.dts ${D}${datadir}/cvwsoc-dts/
    install -m 0644 ${UNPACKDIR}/cvwsoc*.dtsi ${D}${datadir}/cvwsoc-dts/
}

addtask deploy after do_install before do_build
do_deploy() {
    install -d ${DEPLOYDIR}/dts/
    install -m 0644 ${D}${datadir}/cvwsoc-dts/*.dts* ${DEPLOYDIR}/dts/
}

FILES:${PN} = "${datadir}/cvwsoc-dts"

COMPATIBLE_MACHINE = "(cvwsoc|cva6soc|vexriscvsoc|vexiiriscvsoc|naxriscvsoc)"
