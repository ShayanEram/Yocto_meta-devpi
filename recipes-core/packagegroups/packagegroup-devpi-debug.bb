SUMMARY = "Debugging and performance tools for embedded development"
LICENSE = "MIT"

inherit packagegroup

PACKAGES = "${PN}"

RDEPENDS:${PN} = " \
    gdb \
    strace \
    ltrace \
    valgrind \
    perf \
"