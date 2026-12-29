import java.util.Scanner;

public class as11 {
    static int LINEAR_CNT = 0;
    static int BINARY_CNT = 0;
    static final Scanner sc = new Scanner(System.in);

    public static int getInt() {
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

    public static int linear(int[] arr, int num) {
        LINEAR_CNT = 0;

        for (int i = 0; i < arr.length; i++) {
            LINEAR_CNT++;

            if (num == arr[i]) {
                return i;
            }
        }

        return -1;
    }

    public static int binary(int[] arr, int num) {
        BINARY_CNT = 0;
        int low = 0;
        int high = arr.length - 1;
        int mid = (low + high) / 2;

        while (true) {
            BINARY_CNT++;

            System.out.printf("low : %d, mid : %d, high : %d -> %d\n", low, mid, high, arr[mid]);

            if (arr[mid] == num) {
                return mid;
            }
            else if (arr[mid] > num) { // 범위 mid보다 왼쪽에
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }

            mid = (low + high) / 2;

            if (low > high)
                break;
        }

        return -1;
    }

    public static void search(int[] arr, int num) {
        System.out.println("[" + num + " 찾기]");

        int linear_idx = linear(arr, num);
        int binary_idx = binary(arr, num);

        System.out.printf("선형 탐색 : 인덱스 %d, %d번 비교\n", linear_idx, LINEAR_CNT);
        System.out.printf("이진 탐색 : 인덱스 %d, %d번 비교\n", binary_idx, BINARY_CNT);
        System.out.println();
    }

    public static void guess(int max) {
        int guessCnt = 0;

        System.out.printf("1 ~ %d 중 숫자 하나를 마음속으로 정하세요.\n", max);

        int low = 1;
        int high = max;
        int mid = (low + high) / 2;
        System.out.printf("low : %d, high : %d, mid : %d\n", low, high, mid);

        while (true) {
            System.out.println("컴퓨터 : " + mid + " 인가요? [1] UP / [2] DOWN / [3] 정답");
            int reply = getInt();
            guessCnt++;

            switch (reply) {
                case 3:
                    System.out.println("컴퓨터가 " + guessCnt + "번 만에 맞혔습니다!");
                    return;
                case 1:
                    low = mid + 1;
                    mid = (low + high) / 2;
                    break;
                case 2:
                    high = mid - 1;
                    mid = (low + high) / 2;
                    break;
                default:
                    System.out.println("이상하다? 이상하다? 이상하다? 이상하다?");
                    guessCnt--;
            }

            System.out.printf("low : %d, high : %d, mid : %d\n", low, high, mid);

            if (low > high) {
                System.out.println("당신은 그것의 표적이 되었습니다. 거울을 보지 마십시오. 그것과 눈을 마주쳐서는 안 됩니다.");
                return;
            }
        }

    }

    static void main(String[] args) {
        int[] arr = {3, 8, 15, 21, 34, 42, 57, 63, 78, 91};
        int max = 100;

        search(arr, 63);
        search(arr, 3);

        guess(max);
    }
}
