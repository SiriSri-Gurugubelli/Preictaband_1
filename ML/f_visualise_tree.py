import pandas as pd
import matplotlib.pyplot as plt

from sklearn.model_selection import train_test_split
from sklearn.tree import DecisionTreeClassifier, plot_tree

# Load dataset
data = pd.read_csv("final_dataset.csv")
data = data.dropna()
# Features and labels
X = data[['hr', 'ax', 'ay', 'az', 'gx', 'gy', 'gz']]
y = data['label']

# Split dataset
X_train, X_test, y_train, y_test = train_test_split(
    X,
    y,
    test_size=0.2,
    random_state=42
)

# Train model
model = DecisionTreeClassifier(
    random_state=42
)

model.fit(X_train, y_train)

# Plot tree
plt.figure(figsize=(12,8))

plot_tree(
    model,
    feature_names=['hr', 'ax', 'ay', 'az', 'gx', 'gy', 'gz'],
    class_names=['Normal', 'Abnormal'],
    filled=True
)

plt.show()