const express = require("express");
const sqlite3 = require("sqlite3").verbose();
const bodyParser = require("body-parser");

const app = express();
app.use(bodyParser.json());
app.use(express.static("public"));

const db = new sqlite3.Database("database.db");

db.serialize(() => {

  // USERS TABLE
  db.run(`
    CREATE TABLE IF NOT EXISTS users (
      id INTEGER PRIMARY KEY AUTOINCREMENT,
      username TEXT UNIQUE,
      password TEXT
    )
  `);

  // PRODUCTS TABLE
  db.run(`
    CREATE TABLE IF NOT EXISTS products (
      id INTEGER PRIMARY KEY AUTOINCREMENT,
      name TEXT,
      price INTEGER,
      description TEXT
    )
  `);

  // ORDERS TABLE
  db.run(`
    CREATE TABLE IF NOT EXISTS orders (
      id INTEGER PRIMARY KEY AUTOINCREMENT,
      user TEXT,
      product TEXT,
      price INTEGER
    )
  `);

  // INSERT SAMPLE PRODUCTS (only once)
  db.get("SELECT COUNT(*) as count FROM products", (err, row) => {
    if (row.count === 0) {
      db.run(`
        INSERT INTO products (name, price, description) VALUES
        ('Laptop', 50000, 'Powerful laptop'),
        ('Phone', 20000, 'Smartphone'),
        ('Headphones', 3000, 'Wireless headphones')
      `);
    }
  });

});

// REGISTER
app.post("/register", (req, res) => {
  const { username, password } = req.body;
  db.run(
    "INSERT INTO users(username, password) VALUES (?, ?)",
    [username, password],
    () => res.send("Registered")
  );
});

// LOGIN
app.post("/login", (req, res) => {
  const { username, password } = req.body;
  db.get(
    "SELECT * FROM users WHERE username=? AND password=?",
    [username, password],
    (err, row) => {
      row ? res.send("success") : res.send("fail");
    }
  );
});

// GET PRODUCTS
app.get("/products", (req, res) => {
  db.all("SELECT * FROM products", (err, rows) => {
    res.json(rows);
  });
});

// PLACE ORDER
app.post("/order", (req, res) => {
  const { user, product, price } = req.body;
  db.run(
    "INSERT INTO orders(user, product, price) VALUES (?, ?, ?)",
    [user, product, price],
    () => res.send("Order placed")
  );
});

app.listen(3000, () => {
  console.log("Server running on http://localhost:3000");
});
    