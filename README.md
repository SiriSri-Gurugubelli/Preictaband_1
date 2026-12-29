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
''' 
---
## Hardware Components

| Component | Purpose |
| --- | --- |
| ESP32-C3 Super Mini | Main controller and wireless communication |
| MAX30102 | Heart rate and SpO2 measurement |
| MPU6050 | 3-axis accelerometer and gyroscope |
| Buzzer | Local audible alert |
| Battery and Switch | Portable power supply and control |
| Wrist Band | Wearable form factor |

---
## Software

| Part | Technology |
| --- | --- |
| Firmware | Embedded C/C++ |
| Machine Learning | Python, Random Forest |
| Mobile Application | Android Studio |
| Data Processing | Dataset merging, preprocessing and feature extraction |
---
## Machine Learning Pipeline

Sensor Dataset -> Dataset Merging -> Preprocessing and Cleaning -> Feature Extraction -> Model Training and Comparison -> Random Forest Model Export

### Dataset

- Original records: **50,195**
- Records after preprocessing: **41,297**
- Input parameters: Heart rate, SpO2, accelerometer axes and gyroscope axes
- Extracted features: Mean and standard deviation of sensor parameters
- Classes: Normal and Abnormal

### Model Comparison

| Model | Accuracy |
| --- | --- |
| **Random Forest** | **93.61%** |
| Decision Tree | 89.14% |
| Logistic Regression | 88.82% |
| K-Nearest Neighbours | 88.50% |
| Support Vector Machine | 85.94% |

Random Forest was selected because it achieved the highest accuracy among the evaluated models.

### Random Forest Performance

| Metric | Normal Class | Abnormal Class |
| --- | --- | --- |
| Precision | 99% | 89% |
| Recall | 88% | 99% |
| F1-Score | 94% | 94% |

**Overall Accuracy: 93.61%**

|  | Predicted Normal | Predicted Abnormal |
| --- | --- | --- |
| Actual Normal | 145 | 19 |
| Actual Abnormal | 1 | 148 |
---
## Mobile Application

The Seizure Monitor Android application displays:

- Device connection status
- Live heart rate in BPM
- Current health status
- Detection history
- Heart rate graph
- Risk level
- Daily average heart rate
- Number of detected events
- Caretaker alert status

![App Dashboard](images/app_dashboard.jpg)
![Emergency Alert](images/emergency_alert.jpg)

---
## Emergency Alert Flow

Abnormal Pattern Detected -> Emergency Alert Displayed -> Countdown Starts -> Cancelled: Alert Ends / Not Cancelled: Caretaker Called

---
## Future Improvements

- Compact custom PCB instead of the present prototype assembly
- Improved enclosure and wearable comfort
- Larger and more diverse training dataset
- On-device model optimisation
- GPS location sharing during emergencies
- Cloud-based caretaker notifications
- Clinical validation with authorised medical data

---
## Author

**Gurugubelli Siri Sri**
Electronics and Communication Engineering
Vignan's Institute of Information Technology

https://github.com/SiriSri-Gurugubelli
https://www.linkedin.com/in/gurugubelli-siri-sri-62b929374
