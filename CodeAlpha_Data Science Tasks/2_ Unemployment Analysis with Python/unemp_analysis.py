import pandas as pd
import matplotlib.pyplot as plt
import seaborn as sns

# Load dataset
df = pd.read_csv("Unemployment in India.csv")

# Clean column names
df.columns = df.columns.str.strip()

# Convert Date column
df["Date"] = pd.to_datetime(df["Date"])

# Plot unemployment rate over time
plt.figure(figsize=(10,5))
sns.lineplot(x="Date", y="Estimated Unemployment Rate (%)", data=df)
plt.title("Unemployment Rate in India Over Time")
plt.xlabel("Year")
plt.ylabel("Unemployment Rate (%)")
plt.show()
