# Hardware Components

| Component | Purpose |
| --- | --- |
| ESP32-C3 Super Mini | Main controller, Bluetooth communication |
| MAX30102 | Heart rate and SpO2 sensing |
| MPU6050 | Motion and tremor sensing |
| Li-Po Battery | Power supply for wearable band |
| Elastic Band / Enclosure | Wrist wearable housing |

## Notes
- All sensors communicate with the ESP32-C3 over I2C.
- The band continuously monitors physiological and motion signals during the pre-ictal period.
