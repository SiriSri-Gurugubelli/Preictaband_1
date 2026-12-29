import pandas as pd

# Load datasets
normal = pd.read_csv("f_normal_dataset.csv")
abnormal = pd.read_csv("f_abnormal_dataset.csv")

# Merge datasets
combined = pd.concat([normal, abnormal])

# Remove BPM = 0 rows
combined = combined[combined['hr'] != 0]
combined = combined[~((combined['ax'] == -5257) & (combined['ay'] == -7637) & (combined['az'] == -7541))]

# Shuffle dataset
combined = combined.sample(frac=1, random_state=4200268).reset_index(drop=True)

# Save final dataset
combined.to_csv("final_dataset.csv", index=False)

print("Dataset merged successfully")
print(combined.head())