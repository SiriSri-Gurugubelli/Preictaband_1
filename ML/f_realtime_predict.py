
import joblib
import pandas as pd
import numpy as np

# ==========================================
# LOAD TRAINED MODEL
# ==========================================

model = joblib.load("seizure_feature_model.pkl")

print("Real-Time Feature-Based Seizure Detection Started")

# ==========================================
# WINDOW SIZE
# ==========================================

WINDOW_SIZE = 50

# ==========================================
# BUFFERS
# ==========================================

hr_buffer = []

ax_buffer = []
ay_buffer = []
az_buffer = []

gx_buffer = []
gy_buffer = []
gz_buffer = []

# ==========================================
# MAIN LOOP
# ==========================================

while True:

    print("\nEnter Sensor Sample")

    # ======================================
    # INPUT RAW SENSOR VALUES
    # ======================================

    hr = float(input("HR: "))

    ax = float(input("AX: "))
    ay = float(input("AY: "))
    az = float(input("AZ: "))

    gx = float(input("GX: "))
    gy = float(input("GY: "))
    gz = float(input("GZ: "))

    # ======================================
    # STORE VALUES
    # ======================================

    hr_buffer.append(hr)

    ax_buffer.append(ax)
    ay_buffer.append(ay)
    az_buffer.append(az)

    gx_buffer.append(gx)
    gy_buffer.append(gy)
    gz_buffer.append(gz)

    # ======================================
    # KEEP WINDOW SIZE FIXED
    # ======================================

    if len(hr_buffer) > WINDOW_SIZE:

        hr_buffer.pop(0)

        ax_buffer.pop(0)
        ay_buffer.pop(0)
        az_buffer.pop(0)

        gx_buffer.pop(0)
        gy_buffer.pop(0)
        gz_buffer.pop(0)

    # ======================================
    # WAIT UNTIL WINDOW FILLS
    # ======================================

    if len(hr_buffer) < WINDOW_SIZE:

        print(f"\nCollecting samples... {len(hr_buffer)}/{WINDOW_SIZE}")

        continue

    # ======================================
    # FEATURE EXTRACTION
    # ======================================

    hr_mean = np.mean(hr_buffer)
    hr_std  = np.std(hr_buffer)

    ax_mean = np.mean(ax_buffer)
    ax_std  = np.std(ax_buffer)

    ay_mean = np.mean(ay_buffer)
    ay_std  = np.std(ay_buffer)

    az_mean = np.mean(az_buffer)
    az_std  = np.std(az_buffer)

    gx_mean = np.mean(gx_buffer)
    gx_std  = np.std(gx_buffer)

    gy_mean = np.mean(gy_buffer)
    gy_std  = np.std(gy_buffer)

    gz_mean = np.mean(gz_buffer)
    gz_std  = np.std(gz_buffer)

    # ======================================
    # CREATE FEATURE DATAFRAME
    # ======================================

    features = pd.DataFrame([[

        hr_mean,
        hr_std,

        ax_mean,
        ax_std,

        ay_mean,
        ay_std,

        az_mean,
        az_std,

        gx_mean,
        gx_std,

        gy_mean,
        gy_std,

        gz_mean,
        gz_std

    ]], columns=[

        'hr_mean',
        'hr_std',

        'ax_mean',
        'ax_std',

        'ay_mean',
        'ay_std',

        'az_mean',
        'az_std',

        'gx_mean',
        'gx_std',

        'gy_mean',
        'gy_std',

        'gz_mean',
        'gz_std'
    ])

    # ======================================
    # PREDICT
    # ======================================

    prediction = model.predict(features)

    # ======================================
    # DEBUG OUTPUT
    # ======================================

    print("\n==============================")
    print(f"HR_MEAN : {hr_mean:.2f}")
    print(f"AX_STD  : {ax_std:.2f}")
    print(f"GY_STD  : {gy_std:.2f}")

    # ======================================
    # RESULT
    # ======================================

    if prediction[0] == 1:

        print("\nALERT: POSSIBLE SEIZURE DETECTED")

    else:

        print("\nSTATUS: NORMAL")

    print("==============================")
