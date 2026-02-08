SUMMARY = "A recipe to demonstrate how to integrate Qt6 applications using Yocto Project"
LICENSE = "CLOSED"

DEPENDS:append = " cmake qtbase qtdeclarative qtdeclarative-native"
RDEPENDS:${PN}:append = " qtbase qtdeclarative"

SRC_URI:append = " file://yocto-qt6-demo"

S = "${WORKDIR}/yocto-qt6-demo"

inherit pkgconfig qt6-cmake

EXTRA_OECMAKE:append = " --debug-find-pkg=Qt6Quick "