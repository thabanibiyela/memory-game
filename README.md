# 🧠 Memory Card Matching Game

> Flip. Match. Forget. Repeat.

A Java memory card game with multi-player support, persistent high scores, and game replay. Built as OOP coursework — turned out pretty fun.

---

## 🎮 What's the game?

Classic memory card game. Cards are face-down. You flip two at a time. If they match, they stay revealed. If not, they flip back — and you'd better remember where they were. Clear the whole board to win.

**Two flavours:**
- 🙂 **Emoji mode** — 50+ emoji faces. Chaotic. Recommended.
- 🔤 **Classic mode** — Latin letters A–Z. Dignified. Boring.

---

## ✨ Features

- **Customisable boards** — pick any ROW×COL size (as long as the tile count is even)
- **Password-protected accounts** — your high score is yours
- **Global leaderboard** — top 5 players, persisted between sessions
- **Game replay** — watch your last game play back move-by-move
- **Multi-threaded** — board rendering and move recording run concurrently because why not

---

## 🕹️ How to Play

1. Run from `MainDriver.java`
2. Register or log in (5–9 character password, alphanumeric username)
3. Pick your game type, board dimensions, and card flash time
4. Flip cards by entering coordinates: `(row, col) (row, col)`
5. Match everything to finish — new high score? It's saved automatically

---

## 🏆 Scoring

The faster and more efficiently you play, the higher your score:

```
baseScore = (tiles²) - ((moves - perfectFlips)²) - exposureTime
finalScore = baseScore × 200,000
```

- **Fewer moves** = less penalty
- **Less time staring at matched cards** = less exposure penalty
- **Perfect flips** = matching every pair on your first try for that pair

---

## 🗂️ Project Structure

```
src/com/oop/memorygame/
├── drivers/
│   ├── MainDriver.java          # Entry point, menus, game loop
│   ├── Constants.java           # Emoji list, screen config, validation rules
│   ├── BoardThread.java         # Board display + player input (threaded)
│   ├── MoveRecorderThread.java  # Records moves in parallel
│   └── Replayer.java            # Replays saved games
├── gameobjects/
│   ├── Tile.java                # Abstract tile (position, state, matched?)
│   ├── EmojiTile.java           # 🙂 Emoji variant
│   ├── LatinTile.java           # 🔤 Letter variant
│   ├── NewGameBoard.java        # Randomly generates a fresh board
│   ├── LoadGameBoard.java       # Loads board, validates moves, handles matching
│   ├── Move.java                # One move = two tile coordinates
│   ├── MoveCollection.java      # Full move history for a session
│   ├── Player.java              # Name, password, high score
│   └── PlayerGroup.java         # Rankings + leaderboard management
├── filemodifiers/
│   ├── Savable.java             # Interface: "I can be written to a file"
│   ├── FileModifier.java        # Abstract read/write base
│   └── SortedFileModifier.java  # Sorted persistence via TreeSet
└── userinputs/
    ├── GameParameter.java        # Base class for validated inputs
    ├── GameTypeParameter.java    # Emoji or Latin?
    ├── DimensionsParameter.java  # Valid board dimensions
    ├── FlashTime.java            # How long cards stay visible
    └── InputPlayerName.java      # Alphanumeric, max 8 chars
```

### 💾 Data Files

| File | What's in it |
|------|--------------|
| `boardfile.txt` | Current board state |
| `playersfile.txt` | Players, scores, passwords (semicolon-delimited) |
| `movecollection.txt` | Last game's move history |
| `gamesettings.txt` | Saved game configuration |

---

## 🛠️ Tech Stack

- Java
- JUnit — full test suite
- IntelliJ IDEA

---

## 🧪 Tests

```
Test/
├── PlayerTests.java
├── GameBoardTest.java
├── TileTests.java
├── MoveTests.java
├── MoveCollectionTests.java
└── PlayersGroupTest.java
```

Covers players, boards, tiles, moves, collections, and group rankings.
