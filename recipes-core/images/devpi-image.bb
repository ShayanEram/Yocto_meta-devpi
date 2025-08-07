DESCRIPTION = "Custom embedded dev image for Raspberry Pi 5"
LICENSE = "MIT"

inherit core-image-minimal

IMAGE_INSTALL += " \
    packagegroup-devpi-core \
    packagegroup-devpi-python \
    packagegroup-devpi-debug \
"