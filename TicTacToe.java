import java.util.Scanner;

public class TicTacToe {
    static char[][] board = new char[3][3];
    static void initializeBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }
    }
    static void displayBoard() {
        System.out.println("\nCurrent Board:");
        System.out.println("    0   1   2");
        System.out.println("  +---+---+---+");
        for (int i = 0; i < 3; i++) {
            System.out.print(i + " | ");
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " | ");
            }
            System.out.println();
            System.out.println("  +---+---+---+");
        }
    }
    static boolean isValidMove(int row, int col) {
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false;
        }
        if (board[row][col] != '-') {
            return false;
        }
        return true;
    }
    static boolean checkWinner(char player) {

        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player &&
                board[i][1] == player &&
                board[i][2] == player) {
                return true;
            }
        }
        for (int j = 0; j < 3; j++) {
            if (board[0][j] == player &&
                board[1][j] == player &&
                board[2][j] == player) {
                return true;
            }
        }
        if (board[0][0] == player &&
            board[1][1] == player &&
            board[2][2] == player) {
            return true;
        }

        if (board[0][2] == player &&
            board[1][1] == player &&
            board[2][0] == player) {
            return true;
        }

        return false;
    }
    static boolean isBoardFull() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-') {
                    return false;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String currentPlayer = "Nikki";
        boolean playAgain = true;

    
        System.out.println("Welcome to Tic Tac Toe!");
        System.out.println("Instructions:");
        System.out.println("Enter row and column numbers between 0 and 2.");
        System.out.println("Example: 0 1 means row 0, column 1");
        System.out.println("Player 1 = Nikki (N), Player 2 = Siya (S)");

        while (playAgain) {

            initializeBoard();
            boolean gameOver = false;

            displayBoard();

            while (!gameOver) {

                System.out.println("\nPlayer " + currentPlayer + ", enter your move (row column): ");
                int row = sc.nextInt();
                int col = sc.nextInt();
                if (!isValidMove(row, col)) {
                    System.out.println("Invalid move! Try again.");
                    continue;
                }
                board[row][col] = currentPlayer.charAt(0);
                displayBoard();
                if (checkWinner(currentPlayer.charAt(0))) {
                    System.out.println("\nPlayer " + currentPlayer + " wins!");
                    gameOver = true;
                }
                else if (isBoardFull()) {
                    System.out.println("\nGame is a draw!");
                    gameOver = true;
                }
                else {
                    if (currentPlayer.equals("Nikki"))
                        currentPlayer = "Siya";
                    else
                        currentPlayer = "Nikki";
                }
            }
            System.out.println("\nDo you want to play again? (y/n): ");
            char choice = sc.next().charAt(0);

            if (choice == 'y' || choice == 'Y') {
                playAgain = true;
                currentPlayer = "Nikki"; 
            } else {
                playAgain = false;
            }
        }

        System.out.println("\nThank you for playing Tic Tac Toe!");
        sc.close();
    }
}
