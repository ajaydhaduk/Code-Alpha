const express = require("express");
const sqlite3 = require("sqlite3").verbose();
const bodyParser = require("body-parser");

const app = express();   // ✅ app is initialized here
app.use(bodyParser.json());
app.use(express.static("public"));

const db = new sqlite3.Database("database.db");

db.serialize(() => {

  db.run(`CREATE TABLE IF NOT EXISTS users(
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT UNIQUE,
    password TEXT
  )`);

  db.run(`CREATE TABLE IF NOT EXISTS posts(
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    user TEXT,
    content TEXT,
    likes INTEGER DEFAULT 0
  )`);

  db.run(`CREATE TABLE IF NOT EXISTS comments(
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    postId INTEGER,
    user TEXT,
    comment TEXT
  )`);

  db.run(`CREATE TABLE IF NOT EXISTS followers(
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    follower TEXT,
    following TEXT
  )`);
});

/* ✅ DEFAULT ROUTE — REGISTER FIRST */
app.get("/", (req, res) => {
  res.sendFile(__dirname + "/public/register.html");
});

/* AUTH */
app.post("/register", (req, res) => {
  const { username, password } = req.body;
  db.run(
    "INSERT INTO users(username,password) VALUES(?,?)",
    [username, password],
    err => err ? res.send("exists") : res.send("registered")
  );
});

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

/* POSTS */
app.post("/post", (req, res) => {
  const { user, content } = req.body;
  db.run(
    "INSERT INTO posts(user,content) VALUES(?,?)",
    [user, content],
    () => res.send("posted")
  );
});

app.get("/posts", (req, res) => {
  db.all("SELECT * FROM posts ORDER BY id DESC", (err, rows) => {
    res.json(rows);
  });
});

app.post("/like", (req, res) => {
  db.run(
    "UPDATE posts SET likes = likes + 1 WHERE id=?",
    [req.body.id],
    () => res.send("liked")
  );
});

/* COMMENTS */
app.post("/comment", (req, res) => {
  const { postId, user, comment } = req.body;
  db.run(
    "INSERT INTO comments(postId,user,comment) VALUES(?,?,?)",
    [postId, user, comment],
    () => res.send("commented")
  );
});

/* FOLLOW */
app.post("/follow", (req, res) => {
  const { follower, following } = req.body;
  db.run(
    "INSERT INTO followers(follower,following) VALUES(?,?)",
    [follower, following],
    () => res.send("followed")
  );
});

app.listen(4000, () => {
  console.log("Server running at http://localhost:4000");
});
