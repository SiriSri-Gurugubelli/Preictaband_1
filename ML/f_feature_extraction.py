import pandas as pd
import numpy as np

# ==========================================
# LOAD CLEAN DATASET
# ==========================================

data = pd.read_csv("clean_dataset.csv")

# ==========================================
# WINDOW SETTINGS
# ==========================================

WINDOW_SIZE = 50

# ==========================================
# FEATURE STORAGE
# ==========================================

feature_rows = []

# ==========================================
# SLIDING WINDOW
# ==========================================

for i in range(0, len(data) - WINDOW_SIZE):

    window = data.iloc[i:i + WINDOW_SIZE]

    # --------------------------------------
    # FEATURES
    # --------------------------------------

    features = {

        # HEART RATE
        'hr_mean': window['hr'].mean(),
        'hr_std': window['hr'].std(),

        # ACCELERATION
        'ax_mean': window['ax'].mean(),
        'ax_std': window['ax'].std(),

        'ay_mean': window['ay'].mean(),
        'ay_std': window['ay'].std(),

        'az_mean': window['az'].mean(),
        'az_std': window['az'].std(),

        # GYROSCOPE
        'gx_mean': window['gx'].mean(),
        'gx_std': window['gx'].std(),

        'gy_mean': window['gy'].mean(),
        'gy_std': window['gy'].std(),

        'gz_mean': window['gz'].mean(),
        'gz_std': window['gz'].std(),
    }

    # --------------------------------------
    # LABEL
    # --------------------------------------

    label = window['label'].mode()[0]

    features['label'] = label

    feature_rows.append(features)

# ==========================================
# CREATE FEATURE DATASET
# ==========================================

feature_dataset = pd.DataFrame(feature_rows)

# ==========================================
# SAVE FEATURE DATASET
# ==========================================

feature_dataset.to_csv("feature_dataset.csv", index=False)

print("Feature extraction completed")
print(feature_dataset.head())