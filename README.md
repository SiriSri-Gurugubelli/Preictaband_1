<div align="center">

# PreictaBand

### Wearable Pre-Ictal Monitoring and Seizure Alert System

**ESP32-C3 | MPU6050 | Heart Rate & SpO2 Sensing | Random Forest | Android App**

[Prototype](images/prototype.jpg)

</div>

---

## Overview

PreictaBand is a wearable monitoring prototype designed to detect abnormal physiological and motion patterns associated with seizure risk. The band continuously measures heart rate, SpO2, acceleration and gyroscope data, classifies the wearer's condition using a machine learning model, and sends the result to an Android application.

When an abnormal condition is detected, the app raises an emergency alert and automatically calls the caretaker if the alert is not cancelled within the countdown period.

> This is an academic prototype and is not a certified medical device.

---

## Key Features

- Real-time heart rate monitoring
- SpO2 measurement
- 3-axis accelerometer and gyroscope motion sensing
- Machine learning based normal / abnormal classification
- Android app with live health status
- Heart rate history graph
- Risk meter and daily summary
- Event history with timestamps
- Emergency alert with cancellation countdown
- Automatic caretaker calling

---

## System Architecture

```text
Heart Rate & SpO2 Sensor ----+
                             |
MPU6050 Motion Sensor -------+--> ESP32-C3 Super Mini --> ML Classification
                             |              |
                             |              v
                             +------> Android App
                                            |
                              Normal / Emergency Alert
                                            |
                                    Caretaker Call
