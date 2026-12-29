# Hardware Connections

Both sensors use the I2C bus, so they share the same SDA and SCL lines.

| Sensor Pin | Connects To |
| --- | --- |
| MAX30102 VCC | ESP32-C3 3.3V |
| MAX30102 GND | ESP32-C3 GND |
| MAX30102 SDA | ESP32-C3 SDA |
| MAX30102 SCL | ESP32-C3 SCL |
| MPU6050 VCC | ESP32-C3 3.3V |
| MPU6050 GND | ESP32-C3 GND |
| MPU6050 SDA | ESP32-C3 SDA |
| MPU6050 SCL | ESP32-C3 SCL |

## Power
- The wearable is powered by a rechargeable Li-Po battery.
- Sensor data is sent to the Android app over Bluetooth.
