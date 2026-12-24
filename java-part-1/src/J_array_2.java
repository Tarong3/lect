import java.util.Random;
import java.util.Scanner;

public class J_array_2 {
    static final Scanner sc = new Scanner(System.in);

    public static void exam1() {
        int[][] scores = new int[3][2];

        scores[0][0] = 10;
        scores[0][1] = 20;
        scores[1][0] = 30;
        scores[1][1] = 40;
        scores[2][0] = 50;
        scores[2][1] = 60;

        System.out.println(scores.length);
        System.out.println(scores[0].length);

        for (int i = 0; i < scores.length; i++)
            for (int j = 0; j < scores[i].length; j++)
                System.out.printf("scores[%d][%d] = %d\n", i, j, scores[i][j]);
    }

    public static void exam2() {
        int[][] scores = {{1, 2}, {3, 4}};

        for (int i = 0; i < scores.length; i++)
            for (int j = 0; j < scores[i].length; j++)
                System.out.printf("scores[%d][%d] = %d\n", i, j, scores[i][j]);
    }

    public static void exam3() {
        int[][] scores = new int[2][];

        scores[0] = new int[] {1, 2};
        scores[1] = new int[3];

        scores[1][0] = 3;
        scores[1][1] = 4;
        scores[1][2] = 5;

        for (int i = 0; i < scores.length; i++) {
            for (int j = 0; j < scores[i].length; j++)
                System.out.println(scores[i][j]);
        }
    }

    public static void exam5() {
        int[][][] scores = new int[2][2][2];
        int[][][] scores2 = new int[2][2][];
    }

    public static char[][] makeBoard() {
        char[][] board = new char[5][5];

        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                board[row][col] = 'O';
            }
        }

        return board;
    }

    public static void printBoard(char[][] board) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                System.out.print("[" + board[i][j] + "]");
            }
            System.out.println();
        }
    }

    public static void exam6() {
        char[][] board = makeBoard();

        printBoard(board);
    }

    // row행의 가로줄 모두 'X'가 나오도록.
    public static void exam7() {
        char[][] board = makeBoard();

        int row = 2;

        for (int i = 0; i < board[row].length; i++) {
            board[row][i] = 'X';
        }

        printBoard(board);
    }

    // col열의 세로줄 모두 'X'가 나오도록.
    public static void exam8() {
        char[][] board = makeBoard();

        int col = 2;

        for (int row = 0; row < board.length; row++) {
            board[row][col] = 'X';
        }

        printBoard(board);
    }

    public static void exam9() {
        char[][] board = makeBoard();

        for (int row = 0; row < board.length; row++) {
            board[row][row] = 'X';
        }

        printBoard(board);
    }

    public static void exam10() {
        char[][] board = makeBoard();

        for (int row = 0; row < board.length; row++) {
            board[row][board.length - row - 1] = 'X';
        }

        printBoard(board);
    }

    public static void exam11() {
        char[][] board = makeBoard();

        for (int row = 0; row < board.length; row++) {
            board[row][row] = 'X';
            board[row][board.length - row - 1] = 'X';
        }

        printBoard(board);
    }

    // 1 ~ 25
    public static void exam12() {
        Random rand = new Random();

        int[][] board = new int[5][5];
        int value = 1;
        int shuffle = 100;

        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                board[row][col] = value++;
            }
        }

        for (int i = 0; i < shuffle; i++) {
            int a = rand.nextInt(board.length);
            int b = rand.nextInt(board[a].length);
            int c = rand.nextInt(board.length);
            int d = rand.nextInt(board[c].length);

            int temp = board[a][b];
            board[a][b] = board[c][d];
            board[c][d] = temp;
        }

        // 출력
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                System.out.printf("%3d", board[i][j]);
            }
            System.out.println();
        }
    }




    public static boolean check_row(char[][] board) {
        for (int row = 0; row < board.length; row++)
        {
            for (int col = 0; col < board[row].length; col++)
            {
                if (board[row][col] != 'X')
                    break;

                if (col == board[row].length - 1) {

                    return true;
                }
            }
        }

        System.out.println("row 빙고는 없습니다.");

        return false;
    }

    /*
    public static boolean check_col(char[][] board) {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[row].length; col++) {
                if (board[row][col])
            }
        }
    }


    public static boolean check_diagonal(char[][] board) {
        if
    }

    public static boolean check_bingo(char[][] board) {
        if

    }
     */

    static void main(String[] args) {
        exam12();
    }
}
