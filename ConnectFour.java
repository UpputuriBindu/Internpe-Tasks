import java.util.Scanner;

public class ConnectFour {
    static final int ROWS = 6;
    static final int COLS = 7;
    static char[][] board = new char[ROWS][COLS];

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Initialize board
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                board[i][j] = '.';
            }
        }

        char player = 'X';

        while (true) {
            printBoard();

            System.out.print("Player " + player + ", enter column (0-6): ");
            int col = sc.nextInt();

            if (col < 0 || col >= COLS) {
                System.out.println("Invalid column! Try again.");
                continue;
            }

            if (!dropPiece(col, player)) {
                System.out.println("Column is full! Choose another.");
                continue;
            }

            if (checkWin(player)) {
                printBoard();
                System.out.println("Player " + player + " Wins!");
                break;
            }

            if (isBoardFull()) {
                printBoard();
                System.out.println("Game Draw!");
                break;
            }

            player = (player == 'X') ? 'O' : 'X';
        }

        sc.close();
    }

    static void printBoard() {
        System.out.println();
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("0 1 2 3 4 5 6");
    }

    static boolean dropPiece(int col, char player) {
        for (int i = ROWS - 1; i >= 0; i--) {
            if (board[i][col] == '.') {
                board[i][col] = player;
                return true;
            }
        }
        return false;
    }

    static boolean checkWin(char player) {

        // Horizontal
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j <= COLS - 4; j++) {
                if (board[i][j] == player &&
                    board[i][j + 1] == player &&
                    board[i][j + 2] == player &&
                    board[i][j + 3] == player)
                    return true;
            }
        }

        // Vertical
        for (int i = 0; i <= ROWS - 4; i++) {
            for (int j = 0; j < COLS; j++) {
                if (board[i][j] == player &&
                    board[i + 1][j] == player &&
                    board[i + 2][j] == player &&
                    board[i + 3][j] == player)
                    return true;
            }
        }

        // Diagonal (\)
        for (int i = 0; i <= ROWS - 4; i++) {
            for (int j = 0; j <= COLS - 4; j++) {
                if (board[i][j] == player &&
                    board[i + 1][j + 1] == player &&
                    board[i + 2][j + 2] == player &&
                    board[i + 3][j + 3] == player)
                    return true;
            }
        }

        // Diagonal (/)
        for (int i = 3; i < ROWS; i++) {
            for (int j = 0; j <= COLS - 4; j++) {
                if (board[i][j] == player &&
                    board[i - 1][j + 1] == player &&
                    board[i - 2][j + 2] == player &&
                    board[i - 3][j + 3] == player)
                    return true;
            }
        }

        return false;
    }

    static boolean isBoardFull() {
        for (int j = 0; j < COLS; j++) {
            if (board[0][j] == '.')
                return false;
        }
        return true;
    }
}