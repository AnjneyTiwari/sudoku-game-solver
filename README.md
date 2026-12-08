# 🧩 Sudoku Game & Solver Using Java

## 🎓 Project Details

| Field | Details |
| :--- | :--- |
| **Project Title** | Sudoku Game & Solver Using Java |
| **Problem Statement No.** | PS No. 97 |
| **Course** | Data Structures and Algorithms (B.Tech CSE – Data Science) |
| **Session** | 2026–27 |
| **Submitted By** | Anjney Tiwari (ERP ID: `RU-25-10208`) |
| **Under the Guidance of** | Mr. Abhijeet Dutta |
| **Institution** | School of Computer Science and Engineering, Rungta International Skills University, Bhilai, Chhattisgarh |

---

## ✨ Features

### 🎮 Play Mode
- **Interactive 9×9 Board:** Rows and columns are 1-indexed (`1` to `9`); empty cells are displayed as `.`.
- **Constant-Time Validation:** Every move is checked in $O(1)$ time against row, column, and $3 \times 3$ box rules, giving specific conflict feedback (e.g., `Invalid move: 5 already exists in Row 1.`).
- **Protected Clues:** Original given numbers from `puzzle1.txt` are locked and cannot be overwritten.
- **Undo Support:** Uses a `Stack` (LIFO) to undo previous moves cleanly.
- **Smart Hints:** Computes and displays the exact valid digit for any chosen empty cell without modifying the active board.

### ⚡ Solver Mode
- **Automatic Backtracking Solver:** Solves any valid $9 \times 9$ Sudoku grid loaded from `puzzle1.txt` or entered manually via the console.
- **Unsolvable Detection:** Detects invalid or unsolvable puzzle configurations and outputs `No solution exists`.
- **Fallback Support:** Automatically loads the default sample puzzle if `puzzle1.txt` is not present.

---

## 🧠 DSA Concepts & Complexity

| Data Structure / Algorithm | Purpose in Project | Time Complexity | Space Complexity |
| :--- | :--- | :--- | :--- |
| **2D Array (`int[9][9]`)** | Stores the $9 \times 9$ board state alongside a `boolean[9][9]` fixed-cell mask | $O(1)$ access | $O(1)$ fixed (81 cells) |
| **HashSet (Hashing)** | Maintains 9 row, 9 column, and 9 box sets for `isSafe(row, col, num)` | $O(1)$ average lookup/insert/delete | $O(1)$ bounded (27 sets) |
| **Stack (LIFO)** | Tracks move history `{row, col, prevVal, newVal}` for Play Mode Undo | $O(1)$ `push()` / `pop()` | $O(M)$ ($M$ = player moves) |
| **Recursion & Backtracking** | Explores valid digits depth-first and reverts dead-end choices | $O(9^E)$ worst-case ($E$ = empty cells) | $O(E)$ recursion stack |

---

## 🏗️ System Architecture

```text
                +--------------------------------------+
                |      Console UI (Play & Solver)      |
                +------------------+-------------------+
                                   |
                                   v
                +--------------------------------------+
                |           Game Controller            |
                |     Menu & User Command Routing      |
                +------+-----------+-----------+-------+
                       |           |           |
          +------------v---+ +-----v------+ +--v-------------+
          |   Validator    | |   Solver   | |  Move History  |
          | HashSet Checks | |Backtracking| | Stack for Undo |
          |  (O(1) safe)   | | Recursion  | |   (LIFO ops)   |
          +------------+---+ +-----+------+ +--+-------------+
                       |           |           |
                       v           v           v
                +--------------------------------------+
                |             Board Model              |
                |    int[9][9] Grid + boolean[9][9]    |
                +--------------------------------------+
```

---

## 📁 Project Structure

```text
sudoku-game-solver-java/
├── SudokuGameSolver.java      # Complete single-file console application
├── puzzle1.txt                # Sample 9x9 Sudoku input file (0 = empty)
├── README.md                  # Project documentation
└── docs/                      # Project report PDF & presentation slides
```

---

## 🚀 Getting Started

### Prerequisites
- **Java Development Kit (JDK) 8** or higher installed (`java -version` and `javac -version`).

### 1. Clone the Repository
```bash
git clone [https://github.com/](https://github.com/)<your-username>/sudoku-game-solver-java.git
cd sudoku-game-solver-java
```

### 2. Create `puzzle1.txt` (if not already present)
```text
5 3 0 0 7 0 0 0 0
6 0 0 1 9 5 0 0 0
0 9 8 0 0 0 0 6 0
8 0 0 0 6 0 0 0 3
4 0 0 8 0 3 0 0 1
7 0 0 0 2 0 0 0 6
0 6 0 0 0 0 2 8 0
0 0 0 4 1 9 0 0 5
0 0 0 0 8 0 0 7 9
```

### 3. Compile and Run
```bash
javac SudokuGameSolver.java
java SudokuGameSolver
```

---

## 📊 Sample Input & Output

### Input (`puzzle1.txt`)
```text
    1 2 3   4 5 6   7 8 9
  +-------+-------+-------+
1 | 5 3 . | . 7 . | . . . |
2 | 6 . . | 1 9 5 | . . . |
3 | . 9 8 | . . . | . 6 . |
  +-------+-------+-------+
4 | 8 . . | . 6 . | . . 3 |
5 | 4 . . | 8 . 3 | . . 1 |
6 | 7 . . | . 2 . | . . 6 |
  +-------+-------+-------+
7 | . 6 . | . . . | 2 8 . |
8 | . . . | 4 1 9 | . . 5 |
9 | . . . | . 8 . | . 7 9 |
  +-------+-------+-------+
```

### Output (Solver Mode)
```text
Puzzle solved.
    1 2 3   4 5 6   7 8 9
  +-------+-------+-------+
1 | 5 3 4 | 6 7 8 | 9 1 2 |
2 | 6 7 2 | 1 9 5 | 3 4 8 |
3 | 1 9 8 | 3 4 2 | 5 6 7 |
  +-------+-------+-------+
4 | 8 5 9 | 7 6 1 | 4 2 3 |
5 | 4 2 6 | 8 5 3 | 7 9 1 |
6 | 7 1 3 | 9 2 4 | 8 5 6 |
  +-------+-------+-------+
7 | 9 6 1 | 5 3 7 | 2 8 4 |
8 | 2 8 7 | 4 1 9 | 6 3 5 |
9 | 3 4 5 | 2 8 6 | 1 7 9 |
  +-------+-------+-------+
```

---

## ✅ Test Cases

| Test Case | Scenario | Input | Expected Output | Status |
| :--- | :--- | :--- | :--- | :---: |
| **Test Case 1** | Normal Input (Solver Mode) | Sample puzzle from `puzzle1.txt` | Complete valid 9×9 solved grid | ✅ Pass |
| **Test Case 2** | Boundary / Minimum Input | Solved grid with only Row 1, Col 1 empty (`0`) in Solver Mode | `Cell (1,1) = 5` <br> `Puzzle solved.` | ✅ Pass |
| **Test Case 3** | Invalid Move | Play Mode, sample puzzle: place `5` at Row 1, Col 3 | `Invalid move: 5 already exists in Row 1.` | ✅ Pass |
| **Test Case 4** | Valid Move, Undo & Hint | Play Mode, sample puzzle: <br>(a) Place `4` at Row 1, Col 3 <br>(b) Undo last move <br>(c) Hint for Row 1, Col 4 | (a) `Move accepted.` <br>(b) `Move undone. Row 1, Col 3 is empty.` <br>(c) `Hint: Row 1, Col 4 = 6` | ✅ Pass |

---

## 🔮 Future Scope

- **Puzzle Generator & Difficulty Levels:** Generate Easy, Medium, and Hard Sudoku boards with unique solutions.
- **Faster Solving:** Optimize backtracking using Constraint Propagation and Minimum Remaining Values (MRV) heuristics.
- **GUI Interface:** Build an interactive **Java Swing / JavaFX** graphical board with timer, mistake counter, and save/load support.

---

## 👨‍💻 Author

**Anjney Tiwari**  
- **ERP ID:** `RU-25-10208`  
- **Program:** B.Tech in Computer Science & Engineering (Data Science)  
- **University:** Rungta International Skills University, Bhilai, Chhattisgarh  

---

⭐ *If you found this DSA project helpful, consider giving the repository a star!*
