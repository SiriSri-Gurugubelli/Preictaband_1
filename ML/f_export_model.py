import joblib

from micromlgen import port

# Load trained model

model = joblib.load("seizure_feature_model.pkl")

# Convert model to C code

c_code = port(model)

# Save header file

with open("seizure_model.h", "w") as file:
    file.write(c_code)

print("Model exported successfully")