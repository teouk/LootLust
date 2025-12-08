# Jewel Chase

**Jewel Chase** is a tile-based puzzle game developed in JavaFX. Navigate through color-coded levels, collect loot, avoid enemies, and race against the clock to reach the exit.

## 🎮 Game Overview
You play as a jewel thief trying to collect treasures and escape. However, movement is restricted by the color of the floor tiles—you can only move to a tile if it shares a color with your current tile.

### Key Features
* **Unique Movement:** Navigate based on color matching mechanics.
* **Enemies:** Avoid Flying Assassins, Floor-Following Thieves, and Smart Thieves.
* **Items:** Utilize Bombs to clear paths, collect Clocks for extra time, and find Levers to open colored Gates.
* **Progression:** 5 distinct levels with increasing difficulty.
* **Profile System:** Create user profiles to track progress and high scores.
* **Save/Load:** Save your game anytime (F5) and resume later.

## 🕹️ Controls

| Key | Action |
| :--- | :--- |
| **Arrow Keys** | Move (Up, Down, Left, Right) |
| **ESC** | Pause / Unpause Game |
| **F5** | Quick Save |
| **F9** | Quick Load |

## 🚀 How to Run

### Prerequisites
* Java JDK 21
* Maven

### Installation & Execution
1.  Clone or download the repository.
2.  Navigate to the project root directory.
3.  Run the following command using Maven:
    ```bash
    mvn clean javafx:run
    ```

## 👥 The Team (Group 22)

* **Teoman Pisenis** - Main Game Logic, Engine, Rendering, Smart Thief
* **Riordan Williams** - Player Profiles, High Score System
* **James Manley** - Save/Load System, Game Data Serialization
* **Femi Ajayi** - Level Design & Tile Logic
* **Rhys Phillips** - Secretary of the group, NPC logic (Flying Assassin, Floor Thief)
* **Yousif Ageel** - Items & Interactive Objects (Loot, Bombs, Gates)

---
*Developed for CS-230.*
