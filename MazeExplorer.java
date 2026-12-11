import java.util.Scanner;
public class MazeExplorer {
    static String getRow(int r) {
        if (r == 0) return "#########";
        if (r == 1) return "#...#...#";
        if (r == 2) return "###.#.#.#";
        if (r == 3) return "#.....#.#";
        if (r == 4) return "#.#####.#";
        if (r == 5) return "#......E#";
        if (r == 6) return "#########";
        return "";
    }
    static final int ROWS = 7;
    static final int COLS = 9;
    static void printMaze(int pRow, int pCol) {
        System.out.println();
        System.out.println("Legend: # wall, . path, E exit, P player");
        for (int r = 0; r < ROWS; r++) {
            String line = "";
            for (int c = 0; c < COLS; c++) {
                if (r == pRow && c == pCol) {
                    line = line + "P ";
                } else {
                    line = line + getRow(r).charAt(c) + " ";
                }
            }
            System.out.println(line);
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int row = 1;      // позиция игрока
        int col = 1;
        int moves = 0;    // только успешные ходы
        boolean won = false;
        boolean quit = false;
        System.out.println("=== MAZE EXPLORER ===");
        System.out.println("Commands: up, down, left, right, exit");
        while (!won && !quit) {
            printMaze(row, col);
            System.out.println("Moves: " + moves);
            System.out.print("Move: ");
            String command = scanner.nextLine().trim().toLowerCase();
            if (command.equals("exit")) {
                quit = true;
                continue;
            }
            int newRow = row;
            int newCol = col;
            if (command.equals("up")) {
                newRow--;
            } else if (command.equals("down")) {
                newRow++;
            } else if (command.equals("left")) {
                newCol--;
            } else if (command.equals("right")) {
                newCol++;
            } else {
                System.out.println("Invalid command.");
                continue;
            }
            if (newRow < 0 || newRow >= ROWS || newCol < 0 || newCol >= COLS) {
                System.out.println("Outside the maze! You stay.");
            } else if (getRow(newRow).charAt(newCol) == '#') {
                System.out.println("Wall! You stay.");
            } else {
                row = newRow;
                col = newCol;
                moves++;
                System.out.println("Player moves one cell " + command + ".");
                if (getRow(row).charAt(col) == 'E') {
                    won = true;
                }
            }
        }
        if (won) {
            printMaze(row, col);
            System.out.println("You reached the exit!");
        } else {
            System.out.println("You quit before the exit.");
        }
        System.out.println("Successful moves: " + moves);
    }
}