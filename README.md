# 🎯 Number Guessing Game (Java)

A simple console-based number guessing game built in **Java** as part of my journey to learn programming fundamentals.

The computer picks a secret number between 1 and 100, and the player has 7 attempts to guess it. After every guess, the game gives a hint: **too high** or **too low**.

---

## 📚 What I Learned

This project helped me practice core Java concepts:

- **`Random` class**: generating a random number for each round
- **`Scanner` class**: taking user input from the console
- **Loops**: `while` loops for attempts and for "play again"
- **Conditionals**: `if / else if / else` for checking guesses
- **`break` and `continue`**: controlling loop flow
- **Input validation**: using `hasNextInt()` so the program doesn't crash on invalid input
- **Constants**: using `final` for values like `MIN`, `MAX` and `MAX_ATTEMPTS`

---

## ✨ Features

- Random secret number every round
- Limited attempts (7) with an attempt counter
- "Too high" / "Too low" hints
- Handles invalid input (letters, out-of-range numbers) without crashing
- Option to play again after each round

---

## 🛠️ Tech Stack

- **Language:** Java
- **Tools:** VS Code, Git, GitHub

---

## ▶️ How to Run

**Prerequisite:** JDK 8 or higher installed (check with `java -version`).

1. Clone the repository:
   ```
   git clone https://github.com/Maithili4446/number-guessing-game.git
   ```
2. Go into the project folder:
   ```
   cd number-guessing-game
   ```
3. Compile the program:
   ```
   javac NumberGuessingGame.java
   ```
4. Run it:
   ```
   java NumberGuessingGame
   ```

---

## 🎮 Sample Output

```
=== Number Guessing Game ===
I'm thinking of a number between 1 and 100.
You have 7 attempts.

Attempt 1/7 - Enter your guess: 50
Too high!
Attempt 2/7 - Enter your guess: 25
Too low!
Attempt 3/7 - Enter your guess: 37
Correct! You got it in 3 attempt(s).

Play again? (y/n): n

Thanks for playing!
```

---

## 🚀 Future Improvements

- [ ] Add difficulty levels (easy / medium / hard)
- [ ] Track and save the high score to a file
- [ ] Add hints (for example, "the number is even")
- [ ] Reverse mode: the computer guesses my number using binary search
- [ ] Build a GUI version using Swing or JavaFX

---

## 🗺️ My Java Learning Roadmap

- [x] Basics: variables, loops, conditionals
- [x] First project: Number Guessing Game
- [ ] Calculator and Tic-tac-toe
- [ ] OOP: Bank Account System
- [ ] Collections and file handling: Student Management System
- [ ] JDBC and MySQL: Contact Book
- [ ] Spring Boot: REST API project

---

## 👩‍💻 Author

**Maithili Kadam**
GitHub: [@Maithili4446](https://github.com/Maithili4446)

⭐ If you found this helpful, feel free to star the repo!
