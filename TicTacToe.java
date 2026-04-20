import java.util.Scanner;
import java.util.Random;

public class TicTacToe {

    public static void main(String[] args) {

        char[][] board = new char[3][3];

        // Initialize board
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }

        printBoard(board);

        toss();

        // UC3: Get user input
        int slot = getUserInput();
        System.out.println("You selected slot: " + slot);
    }

    // Print board
    public static void printBoard(char[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Toss logic
    public static void toss() {
        Random random = new Random();
        int result = random.nextInt(2);

        if (result == 0) {
            System.out.println("Player 1 starts (X)");
        } else {
            System.out.println("Player 2 starts (X)");
        }
    }

    // UC3: Method to take input
    public static int getUserInput() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a slot number (1-9): ");
        int input = scanner.nextInt();

        return input;
    }
}