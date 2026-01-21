import java.util.InputMismatchException;
import java.util.Scanner;

public class TicTacToe {

    static char[][] board = new char[5][5];
    static Scanner sc = new Scanner(System.in);

    static String player1 = "Player 1";
    static String player2 = "Player 2";

    public static void main(String[] args) {

        initBoard();

        System.out.println("Game started between " + player1 + " and " + player2);
        printBoard();

        boolean playerOneTurn = true;
        int moves = 0;

        while (true) {

            if (playerOneTurn) {
                System.out.println(player1 + "'s turn to play");
                placeMove('X');
                moves++;
                printBoard();

                if (checkWinner('X')) {
                    System.out.println(player1 + " wins");
                    break;
                }
            } else {
                System.out.println(player2 + "'s turn to play");
                placeMove('O');
                moves++;
                printBoard();

                if (checkWinner('O')) {
                    System.out.println(player2 + " wins");
                    break;
                }
            }

            if (moves == 25) {
                System.out.println("Game Draw");
                break;
            }

            playerOneTurn = !playerOneTurn;
        }
    }

    static void initBoard() {
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                board[i][j] = ' ';
            }
        }
    }

    static void placeMove(char symbol) {

        while (true) {
            try {
                int row = sc.nextInt();
                int col = sc.nextInt();

                if (row < 0 || row >= 5 || col < 0 || col >= 5) {
                    throw new ArrayIndexOutOfBoundsException(
                            "Invalid cell! Row and Column must be between 0 and 4."
                    );
                }

                if (board[row][col] != ' ') {
                    throw new IllegalStateException("Cell already filled! Choose another cell.");
                }

                board[row][col] = symbol;
                break;

            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter numbers only.");
                sc.nextLine();
            } catch (ArrayIndexOutOfBoundsException | IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    static boolean checkWinner(char s) {

        for (int i = 0; i < 5; i++) {
            boolean win = true;
            for (int j = 0; j < 5; j++) {
                if (board[i][j] != s) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        for (int j = 0; j < 5; j++) {
            boolean win = true;
            for (int i = 0; i < 5; i++) {
                if (board[i][j] != s) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }

        boolean win = true;
        for (int i = 0; i < 5; i++) {
            if (board[i][i] != s) {
                win = false;
                break;
            }
        }
        if (win) return true;

        win = true;
        for (int i = 0; i < 5; i++) {
            if (board[i][4 - i] != s) {
                win = false;
                break;
            }
        }
        return win;
    }

    static void printBoard() {
        System.out.println();
        System.out.println("Current Board:");

        System.out.print("    ");
        for (int i = 0; i < 5; i++) {
            System.out.print(i + "    ");
        }
        System.out.println();

        for (int i = 0; i < 5; i++) {
            System.out.print("  +");
            for (int j = 0; j < 5; j++) {
                System.out.print("----+");
            }
            System.out.println();

            System.out.print(i + " |");
            for (int j = 0; j < 5; j++) {
                System.out.print(" " + board[i][j] + "  |");
            }
            System.out.println();
        }

        System.out.print("  +");
        for (int j = 0; j < 5; j++) {
            System.out.print("----+");
        }
        System.out.println();
        System.out.println();
    }
}
