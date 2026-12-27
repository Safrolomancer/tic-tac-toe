public class Main {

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

    board[1][1] = currentPlayer;

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                System.out.print(board[row][col] + " ");
            }
            System.out.println();
        }

    }
}