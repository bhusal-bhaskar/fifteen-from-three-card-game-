# 🃏 FifteenFrom3 — Card Game

A terminal-based multiplayer card game built in Java where players try to select 3 cards from a hand of 5 that add up (or get as close as possible) to **15**.

---

## 🎮 How to Play

1. Each player is dealt **5 cards** from a shuffled standard deck
2. Players must **remove at least 2 cards** and keep (or draw) to make a final hand of **3 cards**
3. The goal is to get the 3-card total as **close to 15** as possible
4. The player with the **lowest score** (smallest difference from 15) wins!

### 🌟 Bonus System
| Condition | Bonus |
|-----------|-------|
| All 3 cards same colour | -1 point |
| All 3 cards same suit | -2 points |

---

## ✨ Features

- 👥 1–6 players supported
- 🤖 Computer AI player that automatically picks the best hand
- 🔄 Replay — review all rounds after the game ends
- 🏆 High Score leaderboard saved to highscores.txt
- ♠♥♦♣ Full 52-card deck with suits and ranks

---

## 🚀 How to Run

### Requirements
- Java JDK 8 or above

### Compile
javac *.java

### Run
java FifteenFrom3

---

## 📁 Project Structure

FifteenFrom3/
├── FifteenFrom3.java     — Main game loop and entry point
├── Card.java             — Card model (rank, suit, value)
├── Deck.java             — Full 52-card deck with shuffle
├── Player.java           — Human player logic and hand selection
├── ComputerPlayer.java   — AI player
├── RoundResult.java      — Stores each round for replay
├── HighScoreManager.java — Saves and displays high scores
└── highscores.txt        — Auto-generated high score records

---

## 🧠 How the Computer AI Works

The computer tries every possible combination of 3 cards from its 5-card hand and picks the one with the lowest score (closest to 15, including bonuses).

---

## 👨‍💻 Author

Bhaskar Bhusal
BSc (Hons) Computing Systems — Ulster University, London
vaskarbhusal7@gmail.com

---

## 📜 License

This project was created as part of an academic assignment at Ulster University London.
