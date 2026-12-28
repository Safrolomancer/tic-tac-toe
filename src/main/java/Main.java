import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        String greetings = "Welcome to Tic-Tac-Toe!";
        char currentPlayer = 'X';

        System.out.println(greetings);
        System.out.println("First move is: " + currentPlayer);

        char[][] board = new char[3][3]; // create my board

        // fill the board with empty cells
        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = '.';
            }
        }

        while (true) {
            System.out.println("Player " + currentPlayer + ", your move");

            System.out.println("What is row number (1-3):");
            int PlayerRow = scanner.nextInt() - 1;
            if (PlayerRow > 2 || PlayerRow < 0) {
                System.out.println("Try number from 1 to 3!");
                continue;
            }

            System.out.println("What is col number (1-3):");
            int PlayerCol = scanner.nextInt() - 1;
            if (PlayerCol > 2 || PlayerCol < 0) {
                System.out.println("Try number from 1 to 3!");
                continue;
            }

            // the cell must be empty
            if (board[PlayerRow][PlayerCol] != '.') {
                System.out.println("This cell is taken");
                continue;
            }

            board[PlayerRow][PlayerCol] = currentPlayer;

            // the board
            for (int row = 0; row < 3; row++) {
                for (int col = 0; col < 3; col++) {
                    System.out.print(board[row][col] + " ");
                }
                System.out.println();
            }

            //check the winner once, after the whole board
            if (board[0][0] == currentPlayer && board[0][1] == currentPlayer && board[0][2] == currentPlayer) {
                System.out.println("Player " + currentPlayer + " won!");
                break;
            }

            //change the player last
            if (currentPlayer == 'X') {
                currentPlayer = 'O';
            } else {
                currentPlayer = 'X';
            }
        }
    }
}