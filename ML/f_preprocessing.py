import pandas as pd

# ==========================================
# LOAD DATASET
# ==========================================

data = pd.read_csv("final_dataset.csv")

print("Original rows:", len(data))

# ==========================================
# REMOVE NaN
# ==========================================

data = data.dropna()

# ==========================================
# REMOVE HR = 0
# ==========================================

data = data[data['hr'] > 0]

# ==========================================
# REMOVE MPU6050 OVERFLOW VALUES
# ==========================================

LIMIT = 32000

data = data[
    (data['ax'].abs() < LIMIT) &
    (data['ay'].abs() < LIMIT) &
    (data['az'].abs() < LIMIT) &
    (data['gx'].abs() < LIMIT) &
    (data['gy'].abs() < LIMIT) &
    (data['gz'].abs() < LIMIT)
]

# ==========================================
# REMOVE FROZEN SENSOR VALUES
# ==========================================

data = data[
    ~(
        (data['ax'] == -5257) &
        (data['ay'] == -7637) &
        (data['az'] == -7541)
    )
]

# ==========================================
# RESET INDEX
# ==========================================

data = data.reset_index(drop=True)

# ==========================================
# SAVE CLEAN DATASET
# ==========================================

data.to_csv("clean_dataset.csv", index=False)

print("Cleaned rows:", len(data))
print("Preprocessing completed")