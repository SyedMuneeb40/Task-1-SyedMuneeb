# 🎮 Number Guessing Game

A simple console-based Number Guessing Game developed using Java.  
This project allows the player to guess a randomly generated number between:

```text
1 - 100
```

within limited attempts.

The project demonstrates the practical use of:

- Random Number Generation
- Loops
- Conditional Statements
- Exception Handling
- User Input Validation

---

# 📑 Table of Contents

- Features
- Game Rules
- Technologies Used
- How to Run
- Usage Instructions
- Exception Handling
- Future Improvements

---

# ✨ Features

## 🎲 Random Number Generation

The system generates a random secret number using Java's:

```java
Random
```

class.

---

## 🔢 Limited Guess Attempts

Players get:

```text
5 Attempts
```

to guess the correct number.

---

## 📈 Hint System

The game provides hints after every wrong guess:

- Too High
- Too Low

---

## 🔄 Replay Option

After the game ends, players can choose:

```text
y = Play Again
n = Exit Game
```

---

## ✅ Input Validation

The program validates:

- Numbers must be between `1 - 100`
- Non-numeric input is handled safely

---

# 🕹 Game Rules

1️⃣ The computer generates a random number between:

```text
1 - 100
```

2️⃣ The player gets:

```text
5 guesses
```

3️⃣ After every wrong guess, the system gives a hint.

4️⃣ If the player guesses correctly:

```text
You Win
```

5️⃣ If attempts finish:

```text
You Lost
```

---

# 🚀 Technologies Used

| Technology | Purpose |
|---|---|
| Java | Core Programming |
| Random Class | Generate random number |
| Scanner | User Input |
| Loops | Game repetition |
| Exception Handling | Error handling |

---

# 🛠 How to Run

## 1️⃣ Compile the Program

```bash
javac DecodeLabs_Java_P1.java
```

---

## 2️⃣ Run the Program

```bash
java DecodeLabs_Java_P1
```

---

# 📋 Usage Instructions

## Example Gameplay

```text
ENTER YOUR GUESS: || Remaining Guesses:5
50

Too High
```

---

```text
ENTER YOUR GUESS: || Remaining Guesses:4
25

Too Low
```

---

```text
ENTER YOUR GUESS: || Remaining Guesses:3
37

You Win
```

---

# ❌ Invalid Input Example

```text
ENTER YOUR GUESS:
150

Enter number between 1-100
```

---

# ⚠ Exception Handling

If the user enters invalid input such as:

```text
abc
```

the system catches the error safely using:

```java
InputMismatchException
```

and prevents program crash.

---

# 🔄 Replay Feature

After each game:

```text
Want to Play Again[y/n]?
```

- `y` → Restart game
- `n` → Exit game

---

# 🧠 Concepts Used

| Concept | Usage |
|---|---|
| Random Class | Secret number generation |
| Loops | Game flow |
| Conditional Statements | Hint system |
| Exception Handling | Error prevention |
| Scanner Class | User input |

---

# 🚀 Future Improvements

Possible upgrades:

- Difficulty Levels
- Score System
- Multiplayer Mode
- GUI Version using Java Swing
- Timer-Based Gameplay
- Leaderboard System

---

# 👨‍💻 Author

**[Syed Muneeb Ahmed]**  
Java Developer & Software Engineer