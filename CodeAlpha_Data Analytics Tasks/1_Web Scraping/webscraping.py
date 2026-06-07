import requests
from bs4 import BeautifulSoup
import pandas as pd

url = "https://www.tiobe.com/tiobe-index/"
response = requests.get(url)

soup = BeautifulSoup(response.text, "html.parser")

table = soup.find("table", {"class": "table-top20"})
rows = table.find_all("tr")[1:6]

languages = []
popularity = []

for row in rows:
    cols = row.find_all("td")
    languages.append(cols[3].text.strip())
    popularity.append(cols[4].text.strip())

data = pd.DataFrame({
    "Language": languages,
    "Popularity": popularity
})

data.to_csv("programming_languages.csv", index=False)
print(data)
