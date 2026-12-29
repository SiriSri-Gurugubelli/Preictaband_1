import pandas as pd

from sklearn.model_selection import train_test_split
from sklearn.metrics import (
    accuracy_score,
    confusion_matrix,
    classification_report
)

from sklearn.tree import DecisionTreeClassifier
from sklearn.ensemble import RandomForestClassifier
from sklearn.neighbors import KNeighborsClassifier
from sklearn.linear_model import LogisticRegression
from sklearn.svm import SVC

# Load dataset

data = pd.read_csv("feature_dataset.csv")

# Remove empty rows


# Features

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

# Split dataset

X_train, X_test, y_train, y_test = train_test_split(
    X,
    y,
    test_size=0.2,
    random_state=42
)

# Models

models = {

    "Decision Tree": DecisionTreeClassifier(random_state=42),

    "Random Forest": RandomForestClassifier(
        n_estimators=20,
        random_state=42,
        class_weight='balanced'
    ),

    "KNN": KNeighborsClassifier(),

    "Logistic Regression": LogisticRegression(max_iter=1000),

    "SVM": SVC()

}

# Train and evaluate

for name, model in models.items():

    print(f"\n=== {name} ===")
    model.fit(X_train, y_train)

    y_pred = model.predict(X_test)

    accuracy = accuracy_score(y_test, y_pred)

    
    print("\nAccuracy:")
    print(accuracy)

# Confusion Matrix
    print("\nConfusion Matrix:")
    print(confusion_matrix(y_test, y_pred))

# Classification Report
    print("\nClassification Report:")
    print(classification_report(y_test, y_pred))