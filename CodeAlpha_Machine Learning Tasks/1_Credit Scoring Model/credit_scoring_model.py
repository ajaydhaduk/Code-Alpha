import pandas as pd
from sklearn.model_selection import train_test_split
from sklearn.linear_model import LogisticRegression
from sklearn.metrics import classification_report, roc_auc_score

# Sample dataset
data = {
    "income": [50000, 30000, 80000, 20000, 60000],
    "debt": [10000, 15000, 5000, 20000, 8000],
    "missed_payments": [0, 2, 0, 4, 1],
    "creditworthy": [1, 0, 1, 0, 1]
}

df = pd.DataFrame(data)

X = df.drop("creditworthy", axis=1)
y = df["creditworthy"]

X_train, X_test, y_train, y_test = train_test_split(X, y, test_size=0.3)

model = LogisticRegression()
model.fit(X_train, y_train)

y_pred = model.predict(X_test)
y_prob = model.predict_proba(X_test)[:,1]

print(classification_report(y_test, y_pred))
print("ROC-AUC:", roc_auc_score(y_test, y_prob))
