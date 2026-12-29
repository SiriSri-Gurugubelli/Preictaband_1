import subprocess
import sys

steps = [
    "f_merged_dataset.py",
    "f_preprocessing.py",
    "f_feature_extraction.py",
    "f_train_feature_model.py",
    "f_compare_models.py",
    "f_evaluate_feature_model.py",
    "f_export_model.py"
]

for step in steps:
    print("\n" + "="*60)
    print("RUNNING:", step)
    print("="*60)

    result = subprocess.run([sys.executable, step])

    if result.returncode != 0:
        print("\nERROR IN:", step)
        break

print("\nFINAL PIPELINE COMPLETED")