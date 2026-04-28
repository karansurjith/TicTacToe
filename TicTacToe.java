public class TicTacToe {

    static char[][] board = {
        {' ', ' ', ' '},
        {' ', ' ', ' '},
        {' ', ' ', ' '}
    };

    static char currentPlayer = 'X'; // X = Human, O = Computer

    // UC6: Update board
    public static boolean updateBoard(int row, int col, char symbol) {
        if (row < 0 || row >= 3 || col < 0 || col >= 3) return false;
        if (board[row][col] != ' ') return false;

        board[row][col] = symbol;
        return true;
    }

    // UC7: Computer random move
    public static void computerMove() {
        java.util.Random rand = new java.util.Random();
        boolean moveDone = false;

        while (!moveDone) {
            int slot = rand.nextInt(9) + 1;
            int row = (slot - 1) / 3;
            int col = (slot - 1) % 3;

            moveDone = updateBoard(row, col, 'O');
        }
    }

    // Check win
    public static boolean checkWin(char symbol) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol)
                return true;
            if (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol)
                return true;
        }

        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol)
            return true;

        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol)
            return true;

        return false;
    }

    // Check draw
    public static boolean isDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == ' ') return false;
            }
        }
        return true;
    }

    // Print board
    public static void printBoard() {
        for (int i = 0; i < 3; i++) {
            System.out.println(board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
        }
    }

    // UC8: Game loop
    public static void startGame() {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        boolean gameOver = false;

        while (!gameOver) {

            printBoard();

            if (currentPlayer == 'X') {
                // Human move
                System.out.print("Enter row and column (0-2): ");
                int row = sc.nextInt();
                int col = sc.nextInt();

                if (!updateBoard(row, col, 'X')) {
                    System.out.println("Invalid move, try again.");
                    continue;
                }
            } else {
                // Computer move
                computerMove();
                System.out.println("Computer played.");
            }

            // Check win
            if (checkWin(currentPlayer)) {
                printBoard();
                System.out.println(currentPlayer + " wins!");
                gameOver = true;
                break;
            }

            // Check draw
            if (isDraw()) {
                printBoard();
                System.out.println("It's a draw!");
                gameOver = true;
                break;
            }

            // Switch turn
            currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        }

        sc.close();
    }

    public static void main(String[] args) {
        startGame();
    }
}