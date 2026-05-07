# 🎯 Guess The Number (Java)

A simple and interactive number guessing game built using Java and Swing (JOptionPane). The player tries to guess a randomly generated number within a limited number of attempts while earning points based on performance.

---

## 🧠 Game Description

“Guess the Number” is a beginner-friendly Java project where the computer generates a random number and the user attempts to guess it.

### 🔄 How It Works

1. The system generates a random number between 1 and 100.
2. The user is prompted to enter a guess through a dialog box.
3. The program compares the guess with the generated number.
4. Feedback is provided:
   - Too low
   - Too high
   - Correct guess
5. The round continues until:
   - The correct number is guessed, or
   - The maximum number of attempts is reached

---

## ⚙️ Features

- Random number generation
- GUI-based interaction using JOptionPane
- Multiple rounds support
- Limited attempts per round
- Score tracking system
- Input validation (invalid and out-of-range inputs)
- Exit option at any time

---

## 🏆 Scoring System

Points are awarded based on how quickly the number is guessed:
```bash
Points = (Max Attempts - Attempts Used + 1) × 10
```
- Fewer attempts = Higher score
- Score accumulates across rounds

---

## 📌 Game Rules

- Guess a number between 1 and 100
- Maximum 10 attempts per round
- Each round ends when:
  - The correct number is guessed, or
  - Attempts are exhausted
- Player can choose to continue or exit after each round

---

## 🛠️ Technologies Used

- Java
- Swing (JOptionPane)
- java.util.Random

---

## ▶️ How to Run

1. Make sure Java is installed
2. Save the file as GuessTheNumber.java

Compile:
```bash
javac GuessTheNumber.java
```
Run:
```bash
java GuessTheNumber
```
---

## 🚀 Future Improvements

- Add difficulty levels (Easy / Medium / Hard)
- Build a full GUI using JFrame
- Add high score system
- Provide smarter hints
- Add sound effects

---

## 📚 Learning Outcomes

- Java basics
- Loops and conditional logic
- Exception handling
- GUI interaction using Swing

---

## 🙌 Author

Beginner-friendly Java project for practicing logic building and user interaction.
