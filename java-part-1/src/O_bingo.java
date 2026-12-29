import java.util.Random;
import java.util.Scanner;

public class O_bingo {
    static final Scanner sc = new Scanner(System.in);

    static final int SIZE = 5;
    static final int GOAL = 3;
    static final int SHUFFLE = 50;

    public static int getInt() {
        System.out.println("번호를 입력해 주세요.");

        while (true) {
            if (!sc.hasNextInt()) {
                System.out.println("정수만 입력해 주세요.");
                sc.nextLine();

                continue;
            }

            int num = sc.nextInt();
            sc.nextLine();

            return num;
        }
    }

    public static void fillBoard(int[][] board) {
        int num = 1;

        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                board[row][col] = num++;
            }
        }
    }

    public static void shuffleBoard(int[][] board) {
        Random rand = new Random();
        int a; int b; int c; int d;

        for (int i = 0; i < SHUFFLE; i++) {
            a = rand.nextInt(5);
            b = rand.nextInt(5);
            c = rand.nextInt(5);
            d = rand.nextInt(5);

            int temp = board[a][b];
            board[a][b] = board[c][d];
            board[c][d] = temp;
        }
    }

    public static void printBoard(int[][] board) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board[row][col] == 0) {
                    System.out.printf("%3s ", "X");
                    continue;
                }

                System.out.printf("%3d ", board[row][col]);
            }

            System.out.println();
        }
    }

    public static int countBingo(int[][] board) {
        int bingoCnt = 0;

        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board[row][col] != 0) {
                    break;
                }

                if (col == SIZE - 1) {
                    bingoCnt++;
                }
            }
        }

        for (int col = 0; col < SIZE; col++) {
            for (int row = 0; row < SIZE; row++) {
                if (board[row][col] != 0) {
                    break;
                }

                if (row == SIZE - 1) {
                    bingoCnt++;
                }
            }
        }

        for (int row = 0; row < SIZE; row++) {
            if (board[row][row] != 0) {
                break;
            }

            if (row == SIZE - 1) {
                bingoCnt++;
            }
        }

        for (int row = 0; row < SIZE; row++) {
            if (board[row][SIZE - row - 1] != 0) {
                break;
            }

            if (row == SIZE - 1) {
                bingoCnt++;
            }
        }

        return bingoCnt;
    }

    public static boolean markNumber(int[][] board, int num) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board[row][col] == num) {
                    board[row][col] = 0;

                    return true;
                }
            }
        }

        return false;
    }

    static void main(String[] args) {
        // 판 채우기
        int[][] board = new int[SIZE][SIZE];
        fillBoard(board);
        shuffleBoard(board);

        int count = 0;

        while (true) {
            printBoard(board);
            int bingo = countBingo(board);
            System.out.println("현재 빙고 : " + bingo + "줄");

            if (bingo >= GOAL) {
                System.out.printf("빙고 %d줄 완성! %d번 만에 성공했습니다.", bingo, count);
                return;
            }

            int num = getInt();
            if (markNumber(board, num)) {
                count++;
            }
            else {
                System.out.println("이미 지웠거나 없는 번호입니다.");
            }

            System.out.println();
        }
    }
}