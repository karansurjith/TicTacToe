import java.util.Scanner;

public class TicTacToe {

    public static void main(String[] args) {

        // Step 1: Get user input (UC3)
        int slot = getUserInput();

        // Step 2: Convert slot to row & column (UC4)
        int[] position = convertSlotToIndex(slot);

        int row = position[0];
        int col = position[1];

        // Step 3: Print result
        System.out.println("Row: " + row + ", Column: " + col);
    }

    // UC3: Read user input
    public static int getUserInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a slot number (1-9): ");
        int input = scanner.nextInt();
        return input;
    }

    // UC4: Convert slot (1–9) → (row, col)
    public static int[] convertSlotToIndex(int slot) {
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;
        return new int[]{row, col};
    }
}