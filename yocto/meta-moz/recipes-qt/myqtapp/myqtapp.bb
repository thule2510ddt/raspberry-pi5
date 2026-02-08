SUMMARY = "My Qt6 Application"
LICENSE = "CLOSED"

SRC_URI = " \
    file://myqtapp \
    file://myqtapp.service \
"

S = "${WORKDIR}"

inherit systemd

SYSTEMD_SERVICE:${PN} = "myqtapp.service"
SYSTEMD_AUTO_ENABLE:${PN} = "enable"

RDEPENDS:${PN} += " \
    qtbase \
    qtdeclarative \
    qtquicktimeline \
    qtshadertools \
    qtwayland \
    qtcharts \
    qtgraphs \
    qtmultimedia \
"

do_install() {
    install -d ${D}${bindir}
    install -m 0755 ${WORKDIR}/myqtapp ${D}${bindir}/myqtapp

    install -d ${D}${systemd_system_unitdir}
    install -m 0644 ${WORKDIR}/myqtapp.service \
        ${D}${systemd_system_unitdir}
}

FILES:${PN} += " \
    ${bindir}/myqtapp \
    ${systemd_system_unitdir}/myqtapp.service \
"
