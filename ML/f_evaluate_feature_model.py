import pandas as pd

from sklearn.model_selection import train_test_split
from sklearn.ensemble import RandomForestClassifier
from sklearn.metrics import (
    accuracy_score,
    confusion_matrix,
    classification_report
)

# ==========================================
# LOAD FEATURE DATASET
# ==========================================

data = pd.read_csv("feature_dataset.csv")

normal = data[data['label'] == 0]
abnormal = data[data['label'] == 1]

normal_sampled = normal.sample(
    n=len(abnormal),
    random_state=42
)

balanced_data = pd.concat([
    normal_sampled,
    abnormal
])

balanced_data = balanced_data.sample(
    frac=1,
    random_state=42
)

data = balanced_data

# ==========================================
# FEATURES + LABEL
# ==========================================

X = data.drop('label', axis=1)

y = data['label']

# ==========================================
# TRAIN TEST SPLIT
# ==========================================

X_train, X_test, y_train, y_test = train_test_split(
    X,
    y,
    test_size=0.2,
    random_state=42
)

# ==========================================
# MODEL
# ==========================================

model = RandomForestClassifier(
    n_estimators=20,
    random_state=42,
    class_weight='balanced'
)

# ==========================================
# TRAIN
# ==========================================

model.fit(X_train, y_train)

# ==========================================
# PREDICT
# ==========================================

y_pred = model.predict(X_test)

# ==========================================
# RESULTS
# ==========================================

print("\nAccuracy:")
print(accuracy_score(y_test, y_pred))

print("\nConfusion Matrix:")
print(confusion_matrix(y_test, y_pred))

print("\nClassification Report:")
print(classification_report(y_test, y_pred))