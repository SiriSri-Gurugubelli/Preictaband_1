# Test Observations

## Observations
- Heart rate and SpO2 values were received continuously from the MAX30102 sensor.
- Motion and tremor patterns were detected using the MPU6050 sensor.
- Sensor data was transmitted to the Android app over Bluetooth without noticeable delay.
- The ML model classified the input as Normal or Pre-ictal / Emergency.
- During an emergency condition, the app displayed an alert and notified the caretaker.

## Model Performance
The Random Forest model performance and confusion matrix are shown in the main README.

<p align="center"><img src="../images/sm_ml_1.jpeg" width="250"> <img src="../images/sm_ml_2.jpeg" width="250"></p>
<p align="center"><img src="../images/sm_ml_3.jpeg" width="250"> <img src="../images/sm_ml_4.jpeg" width="250"></p>
