# BookTracker

Java app for the PI 6 assignment. It uses a SQLite database and runs in the terminal.

---

## Setup

First download the SQLite JDBC driver and put it in the `lib/` folder:
https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.45.1.0/sqlite-jdbc-3.45.1.0.jar

---

## Running the app

Open a terminal in the `booktracker/` folder.

Compile:
```
javac -cp "lib/sqlite-jdbc-3.45.1.0.jar" -d out src/booktracker/Main.java src/booktracker/DB.java
```

Run:
```
java -cp "out;lib/sqlite-jdbc-3.45.1.0.jar" booktracker.Main
```

> Mac/Linux: replace `;` with `:` in the run command.

First time you run it, it automatically creates the database and loads all the data.

---

## Menu options

```
1) Add a user
2) Show reading habits for a user
3) Change a book title
4) Delete a reading habit
5) Mean age of all users
6) How many users read a specific book
7) Total pages read by everyone
8) Users who read more than one book
9) Add Name column to User table
0) Exit
```

---

## Database

Two tables — User (userID, age, gender) and ReadingHabit (habitID, book, pagesRead, submissionMoment, user).
