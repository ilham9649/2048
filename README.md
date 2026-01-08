# 2048 Game for Android

A classic 2048 puzzle game implementation for Android with smooth swipe controls and a clean UI.

## Features

- Classic 2048 gameplay mechanics
- Touch/swipe controls for moving tiles
- Score tracking with best score persistence
- Game over and win detection
- New game button
- Responsive grid layout
- Material Design UI

## How to Play

- Swipe in any direction (up, down, left, right) to move all tiles
- When two tiles with the same number touch, they merge into one
- Each merge adds the value to your score
- Try to reach the 2048 tile to win!
- Game ends when no more moves are possible

## Building the Project

### Requirements

- Android Studio Arctic Fox or later
- Android SDK 24 or higher
- Gradle 8.2

### Build Steps

1. Clone or download this project
2. Open the project in Android Studio
3. Sync Gradle files
4. Run on an emulator or physical device

Or build from command line:

```bash
./gradlew assembleDebug
```

## Project Structure

- `MainActivity.java` - Main activity with gesture handling and UI management
- `GameGrid.java` - Core game logic for tile movement and merging
- `Tile.java` - Tile model representing a single tile
- `res/layout/activity_main.xml` - Main UI layout
- `res/values/colors.xml` - Game color scheme

## Game Mechanics

- 4x4 grid
- Random spawn of 2 or 4 valued tiles
- Tiles merge when colliding with same value
- Score increases by merged tile value
- Win condition: Create a 2048 tile
- Lose condition: No valid moves remaining

## License

Free to use and modify.
