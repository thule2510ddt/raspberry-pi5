SUMMARY = "Meta package for building an installable Qt6 toolchain and SDK for Moz Distro"
LICENSE = "MIT"

LIC_FILES_CHKSUM = "file://${COREBASE}/meta/COPYING.MIT;md5=3da9cfbcb788c80a0384361b4de20420"

# Qt6 packages to be included in target sysroot of the SDK
TOOLCHAIN_TARGET_TASK:append = " \
    packagegroup-qt6-essentials \
"
# Qt6 tools to be included in host (native) side of the SDK
TOOLCHAIN_HOST_TASK:append = " \
    nativesdk-packagegroup-qt6-toolchain-host-essentials \
"
# Generate SDK with Qt6 support
inherit populate_sdk populate_sdk_qt6_base
