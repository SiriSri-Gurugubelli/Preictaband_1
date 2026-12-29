import pandas as pd
import joblib

from sklearn.model_selection import train_test_split
from sklearn.ensemble import RandomForestClassifier
from sklearn.metrics import accuracy_score

# ==========================================
# LOAD FEATURE DATASET
# ====================== feature model====================

data = pd.read_csv("feature_dataset.csv")
print(data['label'].value_counts())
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
# RANDOM FOREST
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
# ACCURACY
# ==========================================

accuracy = accuracy_score(y_test, y_pred)



# ==========================================
# SAVE MODEL
# ==========================================

joblib.dump(model, "seizure_feature_model.pkl")

print("Feature model saved successfully")