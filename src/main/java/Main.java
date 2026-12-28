import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        String greetings = "Welcome to Tic-Tac-Toe!";
        char currentPlayer = 'X';


        System.out.println( greetings );
        System.out.println("First move is:" + " " + currentPlayer  );

        char[][] board = new char[3][3]; // create my board

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                board[row][col] = '.'; // make dots visible to simplify UI ref to SOP on line:22
            }
        }

        System.out.println( "What is row number (1-3):");
        int PlayerRow = scanner.nextInt() - 1;

        System.out.println( "What is col number (1-3):");
        int PlayerCol = scanner.nextInt() - 1;

        board[PlayerRow][PlayerCol] = currentPlayer;

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                System.out.print(board[row][col] + " ");
            }
            System.out.println();
        }

    }
}