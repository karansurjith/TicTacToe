public class TicTacToe {

    static char[][] board = {
        {' ', ' ', ' '},
        {' ', ' ', ' '},
        {' ', ' ', ' '}
    };

    // Reusable method to update board
    public static boolean updateBoard(int row, int col, char symbol) {
        // Check if position is within bounds
        if (row < 0 || row >= 3 || col < 0 || col >= 3) {
            System.out.println("Invalid position!");
            return false;
        }

        // Check if cell is already occupied
        if (board[row][col] != ' ') {
            System.out.println("Cell already occupied!");
            return false;
        }

        // State update
        board[row][col] = symbol;
        return true;
    }

    // Display board
    public static void printBoard() {
        for (int i = 0; i < 3; i++) {
            System.out.println(board[i][0] + " | " + board[i][1] + " | " + board[i][2]);
        }
    }

    public static void main(String[] args) {
        updateBoard(1, 1, 'X'); // Example move
        printBoard();
    }
}