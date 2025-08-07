SUMMARY = "Python tools for embedded development and sensor I/O"
LICENSE = "MIT"

inherit packagegroup

PACKAGES = "${PN}"

RDEPENDS:${PN} = " \
    python3 \
    python3-pip \
    python3-numpy \
    python3-serial \
    python3-rpi-gpio \
    python3-opencv \
"