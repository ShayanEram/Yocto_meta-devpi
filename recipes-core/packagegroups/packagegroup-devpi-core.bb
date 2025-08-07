SUMMARY = "Core tools for embedded C/C++ development and sensor I/O"
LICENSE = "MIT"

inherit packagegroup

PACKAGES = "${PN}"

RDEPENDS:${PN} = " \
    gcc \
    g++ \
    make \
    cmake \
    pkgconfig \
    libgpiod \
    i2c-tools \
    spi-tools \
    can-utils \
    curl \
    wget \
    net-tools \
    iproute2 \
    openssh \
"