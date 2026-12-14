# MazeChase 🎮

**MazeChase** is a JavaFX maze game where you collect every coin and reach the exit before time runs out. Each run builds a new random maze, so no two games are the same.

---

## 📸 Screenshot

<img width="535" height="610" alt="MazeChase gameplay" src="https://github.com/user-attachments/assets/9e167b3b-d1d8-464f-ab0c-6727ede96e8a" />

---

## 🧩 How to Play
- Move with the **arrow keys**.
- Collect all the **gold coins**.
- Reach the **green exit** before the timer hits 0.
- Press **F** to toggle fullscreen.

## 🚀 Features
- 🔁 New random maze every run (25 × 25 grid)
- ⏱ 90-second countdown timer
- 💰 10 coins placed at random open cells
- 🚪 Exit only counts as a win once every coin is collected
- 🎨 All graphics drawn by hand on a JavaFX `Canvas`

---

## ⚙️ How It Works
- **Maze generation:** a recursive depth-first search (recursive backtracker) starts at the top-left cell, moves two cells at a time in a random direction, and knocks down the wall in between. This guarantees every open cell is reachable, so all coins and the exit can always be reached.
- **Game loop:** there is no constant frame loop. The board redraws when the player moves and once per second when the timer ticks (JavaFX `Timeline`).

## 🗂 Project Structure
| File | What it does |
|------|--------------|
| `Main.java` | Entry point; launches the JavaFX app |
| `Game.java` | JavaFX `Application` class; hands the window to the controller |
| `GameController.java` | Sets up the scene, handles key presses, checks for a win |
| `Maze.java` | Generates the maze and places coins and the exit |
| `Cell.java` | One grid square: wall, coin or exit |
| `Player.java` | Player position and movement and collision rules |
| `GamePanel.java` | Draws the maze, player, timer bar and end screens |
| `TimerManager.java` | Countdown timer and game-over trigger |

---

## 🛠 Built With
- Java 17+
- JavaFX SDK (tested with 21 and 25)

## 🧪 How to Run

### Prerequisites
- [Java JDK 17+](https://adoptium.net/)
- [JavaFX SDK](https://gluonhq.com/products/javafx/): download it and unzip it anywhere

### Compile
From the project folder, replace `PATH_TO_FX` with the `lib` folder inside your JavaFX SDK:

```bash
javac --module-path PATH_TO_FX --add-modules javafx.controls -d out *.java
```

### Run
```bash
java --module-path PATH_TO_FX --add-modules javafx.controls -cp out Main
```

**Windows example:**
```bash
java --module-path "C:\javafx-sdk-25\lib" --add-modules javafx.controls -cp out Main
```

---

## 👤 Author
**Akhil Joji** · [GitHub](https://github.com/AkhilJoji20) · [LinkedIn](https://www.linkedin.com/in/akhil-joji2006/)
