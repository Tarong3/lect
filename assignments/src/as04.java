import java.util.Scanner;

public class as04 {
    static final int PASSWORD = 1234, FEE = 500;
    static final int MAX_TRY = 3;
    static final Scanner sc = new Scanner(System.in);
    static int in = 0;
    static int out = 0;

    public static boolean login() {
        for (int i = 0; i < MAX_TRY;) {
            System.out.print("비밀번호를 입력하세요 (" + (MAX_TRY - i++) + "회 남음) > ");

            if (!sc.hasNextInt()) {
                System.out.println("숫자만 입력해 주세요.");
                sc.next();

                continue;
            }

            if (sc.nextInt() == PASSWORD) {
                System.out.println("로그인 성공");
                return true;
            }
        }

        System.out.printf("비밀번호를 %d회 틀렸습니다. 프로그램을 종료합니다.\n", MAX_TRY);
        return false;
    }

    public static void printMenu(int balance) {
        System.out.println("\n[1] 입금 / [2] 출금 / [3] 잔액 조회 / [4] 종료");
        System.out.print("메뉴 선택 > ");
    }

    public static int getAmount(String message) {
        while (true) {
            System.out.print(message);

            if (!sc.hasNextInt()) {
                System.out.println("숫자만 입력해 주세요.");
                sc.next();

                continue;
            }

            int amount = sc.nextInt();

            if (amount <= 0) {
                System.out.println("0보다 큰 금액을 입력해 주세요.");
                continue;
            }

            return amount;
        }
    }

    public static int calcWithdraw(int balance, int amount) {
        if (balance - amount - FEE < 0) {
            System.out.println("잔액이 부족합니다.");
            return balance;
        }
        else {
            System.out.println("현재 잔액 : " + (balance - amount - FEE) + "원");
            out++;

            return balance - amount - FEE;
        }
    }

    static void main(String[] args) {
        int balance = 0;

        if (login()) {
            while (true) {
                printMenu(balance);

                switch (sc.nextInt()) {
                    case 4:
                        System.out.printf("입금 %d회, 출금 %d회, 최종 잔액 %d원", in, out, balance);
                        return;
                    case 1:
                        balance += getAmount("입금할 금액 : ");
                        System.out.println("현재 잔액 : " + balance + "원");
                        in++;
                        break;
                    case 2:
                        balance = calcWithdraw(balance, getAmount("출금할 금액 : "));
                        break;
                    case 3:
                        System.out.println("현재 잔액 : " + balance + "원");
                        break;
                    default:
                        System.out.println("올바른 메뉴를 입력해 주십시오.");
                }
            }
        }
    }
}
