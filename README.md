🧩 Sudoku Game & Solver Using Java

A console-based 9×9 Sudoku Game & Automatic Solver developed in Java as part of the Data Structures & Algorithms (DSA) course.

The application features an interactive Play Mode with O(1) move validation, Stack-based Undo, and a Smart Hint System, along with an automated Solver Mode powered by the Recursive Backtracking algorithm.

📌 Project Metadata
Field	Details
Project Title	Sudoku Game & Solver Using Java
Problem Statement (PS No.)	97
Submitted By	Anjney Tiwari
ERP ID	RU-25-10208
Program	B.Tech in Computer Science & Engineering (Data Science)
Guided By	Mr. Abhijeet Dutta
Institution	School of Computer Science & Engineering, Rungta International Skills University, Bhilai
Session	2026–27
✨ Key Features
🎮 1. Play Mode
Interactive 9×9 Grid: Allows players to enter digits from 1–9 into empty cells using 1-based row and column indexing.
Instant O(1) Validation: Checks moves instantly and identifies conflicts in the Row, Column, or 3×3 Box.
Protected Clue Cells: Prevents players from modifying the original given numbers.
Undo Functionality: Uses a LIFO Stack to revert previously made moves.
Smart Hint System: Reveals the correct digit for any selected empty cell without modifying the current game board.
🤖 2. Solver Mode
Automatic Sudoku Solver: Solves valid Sudoku puzzles using the Recursive Backtracking algorithm.
File-Based Input: Loads puzzles from puzzle1.txt.
Built-in Sample Puzzle: Automatically uses a default puzzle if the input file is missing.
Unsolvable Detection: Detects invalid or unsolvable puzzles and displays:

No solution exists

🧠 Data Structures & Algorithms Used
Data Structure / Algorithm	Implementation	Purpose	Complexity
2D Array	int[9][9]	Stores the Sudoku board	O(1) access
Boolean Array	boolean[9][9]	Tracks fixed clue cells	O(1) access
Hashing	HashSet<Integer>[9] for rows, columns, and boxes	Enables fast constraint checking	O(1) average lookup
Stack	Stack<int[]>	Stores move history for Undo functionality	O(1) push/pop
Backtracking	Recursive solveRecursive()	Explores possible values and reverses invalid choices	O(9^E) worst case

Note: E represents the number of empty cells in the Sudoku grid. HashSet operations have O(1) average-case complexity.

📁 Project Structure
text
SudokuGameSolver/
│
├── SudokuGameSolver.java
│   └── Complete single-file Java source code
│
├── puzzle1.txt
│   └── Sample 9×9 Sudoku input file (0 = empty cell)
│
├── Sudoku_Game_Solver_Report.pdf
│   └── University-formatted DSA project report
│
└── README.md
    └── Project documentation

🚀 Getting Started
Prerequisites

Make sure you have the following installed:

Java Development Kit (JDK) 8 or higher
Command Prompt / Terminal
Any Java-compatible IDE (VS Code, IntelliJ IDEA, Eclipse, etc.)

Check your Java installation:

bash
java -version
javac -version

1. Clone the Repository
bash
git clone https://github.com/<your-username>/sudoku-game-solver-java.git


Navigate to the project directory:

bash
cd sudoku-game-solver-java

2. Ensure puzzle1.txt Exists

Create a file named puzzle1.txt in the project root directory and paste the following sample Sudoku puzzle:

text
5 3 0 0 7 0 0 0 0
6 0 0 1 9 5 0 0 0
0 9 8 0 0 0 0 6 0
8 0 0 0 6 0 0 0 3
4 0 0 8 0 3 0 0 1
7 0 0 0 2 0 0 0 6
0 6 0 0 0 0 2 8 0
0 0 0 4 1 9 0 0 5
0 0 0 0 8 0 0 7 9


Note: 0 represents an empty cell. If puzzle1.txt is missing, the application automatically falls back to the built-in sample puzzle.

3. Compile the Java Program
bash
javac SudokuGameSolver.java

4. Run the Application
bash
java SudokuGameSolver

🖥️ Sample Input & Output
Input (puzzle1.txt)

The following Sudoku puzzle is loaded into the application:

text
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

Output (Solver Mode)
text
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

✅ Test Cases Verified
Test Case	Scenario	Input / Operation	Expected Output	Status
TC-1	Normal Input (Solver Mode)	Sample puzzle from puzzle1.txt	Complete valid 9×9 solved grid	✅ PASS
TC-2	Boundary / Minimum Input	Solved grid with only cell (1,1) empty	Cell (1,1) = 5; Puzzle solved	✅ PASS
TC-3	Invalid Move (Play Mode)	Place 5 at Row 1, Column 3	Invalid move: 5 already exists in Row 1	✅ PASS
TC-4	Play, Undo & Hint Flow	Place 4 at (1,3), Undo, then Hint at (1,4)	Move accepted, move undone, Hint = 6	✅ PASS
🔮 Future Scope

The project can be enhanced further with the following features:

Puzzle Generator: Generate Easy, Medium, and Hard Sudoku puzzles with guaranteed unique solutions.
Constraint Propagation & MRV Heuristic: Improve solver performance by selecting the most constrained empty cell first.
Graphical User Interface (GUI): Develop a desktop application using Java Swing or JavaFX.
Game Timer: Add a live timer to track solving time.
Mistake Counter: Track incorrect moves during gameplay.
Save & Load Progress: Allow users to save unfinished puzzles and resume them later.
🙌 Acknowledgments

I would like to express my sincere gratitude to Mr. Abhijeet Dutta for his valuable guidance and support throughout the development of this project.

I also thank the School of Computer Science & Engineering, Rungta International Skills University, Bhilai, for providing the opportunity to develop this project as part of the Data Structures & Algorithms course.

👨‍💻 Author

Anjney Tiwari

ERP ID: RU-25-10208
Course: B.Tech – Computer Science & Engineering (Data Science)
Institution: Rungta International Skills University, Bhilai

⭐ If you find this project useful, consider giving this repository a star!

Made with ❤️ using Java and Data Structures & Algorithms.
