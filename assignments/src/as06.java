import java.util.Random;
import java.util.Scanner;

public class as06 {
    static final Scanner sc = new Scanner(System.in);
    static final Random rand = new Random();

    static final int SIZE = 5;
    static final int SHUFFLE = 50;
    static final int WIN = 3;

    static int COUNT = 0;

    public static int getInt() {
        while (true) {
            if (!sc.hasNextInt()) {
                System.out.println("숫자만 입력해 주세요.");
                sc.nextLine();

                continue;
            }

            int num = sc.nextInt();
            sc.nextLine();
            return num;
        }
    }

    public static int[][] getBoard() {
        int[][] board = new int[SIZE][SIZE];
        int num = 1;

        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                board[row][col] = num++;
            }
        }

        return board;
    }

    public static void printBoard(int[][] board) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                int temp = board[row][col];

                if (temp == 0) {
                    System.out.printf("%4s", "X");
                }
                else {
                    System.out.printf("%4d", temp);
                }
            }

            System.out.println();
        }
    }

    public static int[][] shuffleBoard(int[][] board) {
        for (int i = 0; i < SHUFFLE; i++) {
            int a = rand.nextInt(SIZE);
            int b = rand.nextInt(SIZE);
            int c = rand.nextInt(SIZE);
            int d = rand.nextInt(SIZE);

            int temp = board[a][b];
            board[a][b] = board[c][d];
            board[c][d] = temp;
        }

        return board;
    }

    public static void markBoard(int[][] board, int num) {
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (num == board[row][col]) {
                    board[row][col] = 0;
                    COUNT++;

                    System.out.println();
                    return;
                }
            }
        }

        System.out.println("이미 지웠거나 없는 번호입니다.");
        System.out.println();
    }

    public static int countBingos(int[][] board) {
        int bingo = 0;

        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                if (board[row][col] != 0) {
                    break;
                }

                if (col == SIZE - 1) {
                    bingo++;
                }
            }
        }

        for (int col = 0; col < SIZE; col++) {
            for (int row = 0; row < SIZE; row++) {
                if (board[row][col] != 0) {
                    break;
                }

                if (row == SIZE - 1) {
                    bingo++;
                }
            }
        }

        for (int row = 0; row < SIZE; row++) {
            if (board[row][row] != 0) {
                break;
            }

            if (row == SIZE - 1) {
                bingo++;
            }
        }

        for (int row = 0; row < SIZE; row++) {
            if (board[row][SIZE - row - 1] != 0) {
                break;
            }

            if (row == SIZE - 1) {
                bingo++;
            }
        }

        System.out.printf("현재 빙고 : %d줄\n", bingo);
        return bingo;
    }

    public static void run() {
        int[][] board = shuffleBoard(getBoard());
        int num = -1;
        int bingo = 0;

        while (true) {
            printBoard(board);
            bingo = countBingos(board);
            if (bingo >= WIN) {
                System.out.printf("빙고 %d줄 완성! %d번 만에 성공했습니다.", bingo, COUNT);
                return;
            }


            System.out.println("번호를 입력하세요.");
            num = getInt();

            markBoard(board, num);
        }
    }

    static void main(String[] args) {
        run();
    }
}
