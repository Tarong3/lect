import java.util.Scanner;

public class as05 {
    static final Scanner sc = new Scanner(System.in);

    public static int getMenu() {

        int menu = 0;

        while (true) {
            System.out.println("====================================");
            System.out.println("[1] 더하기 / [2] 빼기 / [3] 곱하기 ");
            System.out.println("[4] 나누기 / [5] 나머지 / [6] 종료");
            System.out.println("====================================");
            System.out.print("원하는 연산을 선택하세요 > ");

            menu = getInt();

            if (menu > 0 && menu < 7)
                return menu;
            else
                System.out.println("올바른 번호를 입력해 주세요.\n");
        }
    }

    public static int getInt() {
        while (true) {
            if (!sc.hasNextInt()) {
                System.out.println("숫자만 입력해 주세요.");
                String next = sc.nextLine();

                continue;
            }

            return sc.nextInt();
        }
    }

    public static boolean operate(int menu) {
        if (menu == 6) {
            System.out.println("계산기를 종료합니다.");
            return false;
        }

        System.out.print("첫 번째 수를 입력하세요 > ");
        int int1 = getInt();

        System.out.print("두 번째 수를 입력하세요 > ");
        int int2 = getInt();

        switch (menu) {
            case 1:
                System.out.printf("%d + %d = %d\n", int1, int2, int1 + int2);
                break;
            case 2:
                System.out.printf("%d - %d = %d\n", int1, int2, int1 - int2);
                break;
            case 3:
                System.out.printf("%d * %d = %d\n", int1, int2, int1 * int2);
                break;
            case 4:
                if (int2 == 0) {
                    System.out.println("0으로 나눌 수 없습니다.");
                    return true;
                }
                System.out.printf("%d / %d = %.1f\n", int1, int2, (float)int1 / int2);
                break;
            case 5:
                if (int2 == 0) {
                    System.out.println("0으로 나눌 수 없습니다.");
                    return true;
                }
                System.out.printf("%d %% %d = %d\n", int1, int2, int1 % int2);
                break;
            default:
                System.out.println("이 글을 보고 있다면 도망치십시오. 그것에게 잡혀서는 안 됩니다.");
        }

        return true;
    }

    public static void run() {
        while (operate(getMenu())) {
            System.out.println();
        };
    }

    static void main(String[] args) {
        run();
    }
}
