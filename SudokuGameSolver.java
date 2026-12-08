import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Stack;

public class SudokuGameSolver {

    private static final int SIZE = 9;
    private static final String DEFAULT_FILE = "puzzle1.txt";

    // Default sample puzzle (used as fallback if puzzle1.txt is not found)
    private static final int[][] SAMPLE_PUZZLE = {
        {5, 3, 0, 0, 7, 0, 0, 0, 0},
        {6, 0, 0, 1, 9, 5, 0, 0, 0},
        {0, 9, 8, 0, 0, 0, 0, 6, 0},
        {8, 0, 0, 0, 6, 0, 0, 0, 3},
        {4, 0, 0, 8, 0, 3, 0, 0, 1},
        {7, 0, 0, 0, 2, 0, 0, 0, 6},
        {0, 6, 0, 0, 0, 0, 2, 8, 0},
        {0, 0, 0, 4, 1, 9, 0, 0, 5},
        {0, 0, 0, 0, 8, 0, 0, 7, 9}
    };

    private int[][] board = new int[SIZE][SIZE];
    private boolean[][] fixed = new boolean[SIZE][SIZE];
    private HashSet<Integer>[] rows;
    private HashSet<Integer>[] cols;
    private HashSet<Integer>[] boxes;
    private Stack<int[]> moveHistory = new Stack<>();
    private boolean initialBoardValid = true;

    public SudokuGameSolver() {
        initSets();
    }

    @SuppressWarnings("unchecked")
    private void initSets() {
        rows = new HashSet[SIZE];
        cols = new HashSet[SIZE];
        boxes = new HashSet[SIZE];
        for (int i = 0; i < SIZE; i++) {
            rows[i] = new HashSet<>();
            cols[i] = new HashSet<>();
            boxes[i] = new HashSet<>();
        }
    }

    private static int getBoxIndex(int r, int c) {
        return (r / 3) * 3 + (c / 3);
    }

    // O(1) safety check using row, column, and 3x3 box HashSets
    private static boolean isSafe(int r, int c, int num,
                                  HashSet<Integer>[] rSets,
                                  HashSet<Integer>[] cSets,
                                  HashSet<Integer>[] bSets) {
        return !rSets[r].contains(num)
                && !cSets[c].contains(num)
                && !bSets[getBoxIndex(r, c)].contains(num);
    }

    private boolean isSafe(int r, int c, int num) {
        return isSafe(r, c, num, rows, cols, boxes);
    }

    private static void placeDigit(int[][] b, int r, int c, int num,
                                   HashSet<Integer>[] rSets,
                                   HashSet<Integer>[] cSets,
                                   HashSet<Integer>[] bSets) {
        b[r][c] = num;
        rSets[r].add(num);
        cSets[c].add(num);
        bSets[getBoxIndex(r, c)].add(num);
    }

    private static void removeDigit(int[][] b, int r, int c, int num,
                                    HashSet<Integer>[] rSets,
                                    HashSet<Integer>[] cSets,
                                    HashSet<Integer>[] bSets) {
        b[r][c] = 0;
        rSets[r].remove(num);
        cSets[c].remove(num);
        bSets[getBoxIndex(r, c)].remove(num);
    }

    // Load a 9x9 grid into the board and populate HashSets
    public void loadGrid(int[][] grid) {
        initSets();
        moveHistory.clear();
        initialBoardValid = true;

        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                int val = grid[r][c];
                board[r][c] = 0;
                fixed[r][c] = false;

                if (val < 0 || val > 9) {
                    initialBoardValid = false;
                } else if (val != 0) {
                    if (!isSafe(r, c, val)) {
                        initialBoardValid = false;
                    }
                    placeDigit(board, r, c, val, rows, cols, boxes);
                    fixed[r][c] = true;
                }
            }
        }
    }

    // Load puzzle from puzzle1.txt (falls back to built-in sample if file missing)
    public void loadFromFile(String filename) {
        int[][] grid = new int[SIZE][SIZE];
        File file = new File(filename);

        if (!file.exists()) {
            System.out.println("Note: '" + filename + "' not found. Loading built-in sample puzzle.");
            loadGrid(SAMPLE_PUZZLE);
            return;
        }

        try (Scanner fileScanner = new Scanner(file)) {
            for (int r = 0; r < SIZE; r++) {
                for (int c = 0; c < SIZE; c++) {
                    if (!fileScanner.hasNextInt()) {
                        System.out.println("Invalid file format in '" + filename + "'. Loading built-in sample puzzle.");
                        loadGrid(SAMPLE_PUZZLE);
                        return;
                    }
                    grid[r][c] = fileScanner.nextInt();
                }
            }
            loadGrid(grid);
            System.out.println("Puzzle loaded successfully from " + filename + ".");
        } catch (FileNotFoundException e) {
            System.out.println("Error reading '" + filename + "'. Loading built-in sample puzzle.");
            loadGrid(SAMPLE_PUZZLE);
        }
    }

    // Load a custom 9x9 puzzle from console input (useful for custom/boundary test cases)
    public void loadCustomPuzzle(Scanner sc) {
        int[][] grid = new int[SIZE][SIZE];
        System.out.println("Enter 9 rows with 9 space-separated digits (0 for empty cell):");
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                while (!sc.hasNextInt()) {
                    sc.next();
                }
                grid[r][c] = sc.nextInt();
            }
        }
        loadGrid(grid);
        System.out.println("Custom puzzle loaded.");
    }

    // Recursive backtracking solver
    private static boolean solveRecursive(int[][] b,
                                          HashSet<Integer>[] rSets,
                                          HashSet<Integer>[] cSets,
                                          HashSet<Integer>[] bSets) {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (b[r][c] == 0) {
                    for (int n = 1; n <= 9; n++) {
                        if (isSafe(r, c, n, rSets, cSets, bSets)) {
                            placeDigit(b, r, c, n, rSets, cSets, bSets);
                            if (solveRecursive(b, rSets, cSets, bSets)) {
                                return true;
                            }
                            removeDigit(b, r, c, n, rSets, cSets, bSets);
                        }
                    }
                    return false; // Dead end -> backtrack
                }
            }
        }
        return true; // All cells filled
    }

    // Solver Mode entry point
    public void runSolverMode() {
        System.out.println("\n--- Initial Puzzle ---");
        printBoard(board);

        if (!initialBoardValid) {
            System.out.println("No solution exists");
            return;
        }

        // Check if only a single cell is empty (boundary case tracking)
        int emptyCount = 0;
        int singleR = -1, singleC = -1;
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (board[r][c] == 0) {
                    emptyCount++;
                    singleR = r;
                    singleC = c;
                }
            }
        }

        if (solveRecursive(board, rows, cols, boxes)) {
            if (emptyCount == 1) {
                System.out.printf("Cell (%d,%d) = %d%n", singleR + 1, singleC + 1, board[singleR][singleC]);
            }
            System.out.println("Puzzle solved.");
            printBoard(board);
        } else {
            System.out.println("No solution exists");
        }
    }

    // Play Mode: Place a number with detailed O(1) validation
    public void makeMove(int row1Based, int col1Based, int num) {
        if (row1Based < 1 || row1Based > 9 || col1Based < 1 || col1Based > 9 || num < 1 || num > 9) {
            System.out.println("Invalid input: Row, Column, and Number must be between 1 and 9.");
            return;
        }

        int r = row1Based - 1;
        int c = col1Based - 1;

        if (fixed[r][c]) {
            System.out.printf("Invalid move: Cell (%d, %d) is a given cell and cannot be changed.%n",
                    row1Based, col1Based);
            return;
        }

        int prevVal = board[r][c];
        if (prevVal == num) {
            System.out.println("Move accepted.");
            return;
        }

        // Temporarily remove previous player-placed value before checking constraints
        if (prevVal != 0) {
            removeDigit(board, r, c, prevVal, rows, cols, boxes);
        }

        if (!isSafe(r, c, num)) {
            String reason = getConflictMessage(r, c, num);
            // Restore previous value if there was one
            if (prevVal != 0) {
                placeDigit(board, r, c, prevVal, rows, cols, boxes);
            }
            System.out.println(reason);
            return;
        }

        placeDigit(board, r, c, num, rows, cols, boxes);
        moveHistory.push(new int[]{r, c, prevVal, num});
        System.out.println("Move accepted.");

        if (isBoardComplete()) {
            printBoard(board);
            System.out.println("Congratulations! Puzzle solved.");
        }
    }

    private String getConflictMessage(int r, int c, int num) {
        if (rows[r].contains(num)) {
            return String.format("Invalid move: %d already exists in Row %d.", num, r + 1);
        }
        if (cols[c].contains(num)) {
            return String.format("Invalid move: %d already exists in Column %d.", num, c + 1);
        }
        return String.format("Invalid move: %d already exists in 3x3 Box %d.", num, getBoxIndex(r, c) + 1);
    }

    // Play Mode: Undo last move using Stack (LIFO)
    public void undoMove() {
        if (moveHistory.isEmpty()) {
            System.out.println("No moves to undo.");
            return;
        }

        int[] last = moveHistory.pop(); // {r, c, prevVal, newVal}
        int r = last[0], c = last[1], prevVal = last[2], newVal = last[3];

        removeDigit(board, r, c, newVal, rows, cols, boxes);
        if (prevVal != 0) {
            placeDigit(board, r, c, prevVal, rows, cols, boxes);
            System.out.printf("Move undone. Row %d, Col %d restored to %d.%n", r + 1, c + 1, prevVal);
        } else {
            System.out.printf("Move undone. Row %d, Col %d is empty.%n", r + 1, c + 1);
        }
    }

    // Play Mode: Compute a hint for a specific cell without modifying current board
    @SuppressWarnings("unchecked")
    public void showHint(int row1Based, int col1Based) {
        if (row1Based < 1 || row1Based > 9 || col1Based < 1 || col1Based > 9) {
            System.out.println("Invalid input: Row and Column must be between 1 and 9.");
            return;
        }

        int r = row1Based - 1;
        int c = col1Based - 1;

        if (board[r][c] != 0) {
            System.out.printf("Cell (%d, %d) is already filled with %d.%n", row1Based, col1Based, board[r][c]);
            return;
        }

        if (!initialBoardValid) {
            System.out.println("No solution exists for this puzzle.");
            return;
        }

        // Clone current board and HashSets to solve safely
        int[][] copy = new int[SIZE][SIZE];
        HashSet<Integer>[] rCopy = new HashSet[SIZE];
        HashSet<Integer>[] cCopy = new HashSet[SIZE];
        HashSet<Integer>[] bCopy = new HashSet[SIZE];

        for (int i = 0; i < SIZE; i++) {
            rCopy[i] = new HashSet<>(rows[i]);
            cCopy[i] = new HashSet<>(cols[i]);
            bCopy[i] = new HashSet<>(boxes[i]);
            System.arraycopy(board[i], 0, copy[i], 0, SIZE);
        }

        if (solveRecursive(copy, rCopy, cCopy, bCopy)) {
            System.out.printf("Hint: Row %d, Col %d = %d%n", row1Based, col1Based, copy[r][c]);
        } else {
            System.out.println("No solution exists from the current board state. Try undoing recent moves.");
        }
    }

    private boolean isBoardComplete() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                if (board[r][c] == 0) return false;
            }
        }
        return true;
    }

    public void printBoard(int[][] b) {
        System.out.println("    1 2 3   4 5 6   7 8 9");
        System.out.println("  +-------+-------+-------+");
        for (int r = 0; r < SIZE; r++) {
            System.out.print((r + 1) + " | ");
            for (int c = 0; c < SIZE; c++) {
                System.out.print((b[r][c] == 0 ? "." : b[r][c]) + " ");
                if ((c + 1) % 3 == 0) System.out.print("| ");
            }
            System.out.println();
            if ((r + 1) % 3 == 0) {
                System.out.println("  +-------+-------+-------+");
            }
        }
    }

    public void runPlayMode(Scanner sc) {
        if (!initialBoardValid) {
            System.out.println("Loaded puzzle is invalid. Please load a valid puzzle first.");
            return;
        }

        while (true) {
            System.out.println();
            printBoard(board);
            System.out.println("Play Mode Options:");
            System.out.println("1. Place number (row col num)");
            System.out.println("2. Undo last move");
            System.out.println("3. Get Hint (row col)");
            System.out.println("4. Auto-Solve remaining board");
            System.out.println("5. Return to Main Menu");
            System.out.print("Enter choice: ");

            if (!sc.hasNextInt()) {
                sc.next();
                System.out.println("Please enter a valid option (1-5).");
                continue;
            }
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Row (1-9), Column (1-9), and Number (1-9): ");
                    int r = sc.nextInt();
                    int c = sc.nextInt();
                    int num = sc.nextInt();
                    makeMove(r, c, num);
                    break;
                case 2:
                    undoMove();
                    break;
                case 3:
                    System.out.print("Enter Row (1-9) and Column (1-9) for Hint: ");
                    int hr = sc.nextInt();
                    int hc = sc.nextInt();
                    showHint(hr, hc);
                    break;
                case 4:
                    runSolverMode();
                    return;
                case 5:
                    return;
                default:
                    System.out.println("Invalid option. Choose 1-5.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SudokuGameSolver game = new SudokuGameSolver();
        game.loadFromFile(DEFAULT_FILE);

        while (true) {
            System.out.println("\n====================================");
            System.out.println("     SUDOKU GAME & SOLVER (JAVA)    ");
            System.out.println("====================================");
            System.out.println("1. Play Mode");
            System.out.println("2. Solver Mode (Backtracking)");
            System.out.println("3. Reload Sample Puzzle (" + DEFAULT_FILE + ")");
            System.out.println("4. Enter Custom Puzzle");
            System.out.println("5. Exit");
            System.out.print("Select an option: ");

            if (!sc.hasNextInt()) {
                sc.next();
                System.out.println("Please enter a valid number (1-5).");
                continue;
            }
            int option = sc.nextInt();

            switch (option) {
                case 1:
                    game.runPlayMode(sc);
                    break;
                case 2:
                    game.runSolverMode();
                    break;
                case 3:
                    game.loadFromFile(DEFAULT_FILE);
                    break;
                case 4:
                    game.loadCustomPuzzle(sc);
                    break;
                case 5:
                    System.out.println("Exiting Sudoku Game & Solver. Goodbye!");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid option. Please choose 1-5.");
            }
        }
    }
}