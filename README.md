# Memory Card Matching Game

A Java-based memory card game with multi-player support, persistent high scores, and game replay — built as OOP coursework.

## Features

- **Two game modes:** Emoji (50+ unique emoji cards) or Classic (Latin letters A–Z)
- **Customisable boards:** Choose any ROW×COL dimensions (even tile count required)
- **Multi-player:** Register and log in with password-protected accounts
- **Leaderboard:** Top 5 players tracked across sessions
- **Game replay:** Replay your last game move-by-move
- **Concurrent architecture:** Board display and move recording run on separate threads

## How to Play

1. Run the game from `MainDriver.java`
2. Register or log in
3. Choose a game type, board size, and card flash time
4. Enter move coordinates in `(row, col) (row, col)` format to flip pairs
5. Match all pairs to finish — your score is saved if it's a new high score

## Scoring

```
baseScore = (tiles²) - ((moves - perfectFlips)²) - exposureTime
finalScore = baseScore × 200,000
```

Fewer moves and less time spent viewing flipped cards = higher score.

## Project Structure

```
src/com/oop/memorygame/
├── drivers/
│   ├── MainDriver.java          # Main menu and game loop
│   ├── Constants.java           # Emoji list, screen config, validation
│   ├── BoardThread.java         # Board display and input (threaded)
│   ├── MoveRecorderThread.java  # Parallel move recording
│   └── Replayer.java            # Game replay logic
├── gameobjects/
│   ├── Tile.java                # Abstract tile base class
│   ├── EmojiTile.java           # Emoji card variant
│   ├── LatinTile.java           # Latin letter card variant
│   ├── NewGameBoard.java        # Board creation with random card placement
│   ├── LoadGameBoard.java       # Board loading, move validation, match logic
│   ├── Move.java                # Single move (two coordinates)
│   ├── MoveCollection.java      # Move history for a session
│   ├── Player.java              # Player with name, password, high score
│   └── PlayerGroup.java         # Player management and rankings
├── filemodifiers/
│   ├── Savable.java             # Interface for file-serialisable objects
│   ├── FileModifier.java        # Abstract file I/O base
│   └── SortedFileModifier.java  # Sorted file storage using TreeSet
└── userinputs/
    ├── GameParameter.java        # Base class for validated inputs
    ├── GameTypeParameter.java    # Game type selection (1=Emoji, 2=Latin)
    ├── DimensionsParameter.java  # Board dimension validation
    ├── FlashTime.java            # Card reveal time validation
    └── InputPlayerName.java      # Username validation (alphanumeric, max 8 chars)
```

### Data Files

| File | Contents |
|------|----------|
| `boardfile.txt` | Current game board state |
| `playersfile.txt` | Players, high scores, passwords (semicolon-delimited) |
| `movecollection.txt` | Move history from last game |
| `gamesettings.txt` | Game configuration |

## Tech Stack

- Java
- JUnit (unit testing)
- IntelliJ IDEA

## Tests

Located in `/Test/`, covering: players, game board, tiles, moves, move collections, and player group management.

```
Test/
├── PlayerTests.java
├── GameBoardTest.java
├── TileTests.java
├── MoveTests.java
├── MoveCollectionTests.java
└── PlayersGroupTest.java
```
