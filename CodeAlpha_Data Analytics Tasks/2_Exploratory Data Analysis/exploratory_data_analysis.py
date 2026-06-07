import pandas as pd

df = pd.read_csv("programming_languages.csv")
print(df.info())
print(df.describe())