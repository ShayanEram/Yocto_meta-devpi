# meta-devpi

A custom Yocto layer for embedded development on Raspberry Pi 5.

## Features

- Modular packagegroups for C/C++ and Python development
- Sensor I/O support (GPIO, I2C, SPI, CAN)
- OpenCV integration for computer vision
- TCP/IP networking tools
- Debugging and performance analysis tools
- Designed for cross-compilation with Yocto SDK

## Usage

1. Clone this layer into your Yocto workspace
2. Add it to your build with `bitbake-layers add-layer`
3. Build the image: `bitbake devpi-image`
4. Generate SDK: `bitbake devpi-image -c populate_sdk`

## Structure

- `conf/layer.conf`: Layer registration
- `recipes-core/images/devpi-image.bb`: Custom image
- `recipes-core/packagegroups/`: Modular dev tool bundles

## License

MIT