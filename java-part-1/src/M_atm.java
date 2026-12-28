import java.util.Scanner;

public class M_atm {
    static final int PASSWORD = 1234, MAX_TRY = 3;

    public static int getPassword() {
        Scanner sc = new Scanner(System.in);
        System.out.println("비밀번호를 입력해 주세요.");

        return sc.nextInt();
    }

    public static void printMenu() {
        System.out.println("================ ATM ================");
        System.out.println("[1] 입금 / [2] 출금 / [3] 잔액 조회 / [4] 종료");
        System.out.println("================ ATM ================");
    }

    public static int getChoice() {
        Scanner sc = new Scanner(System.in);

        System.out.println("원하는 번호를 입력하세요.");

        return sc.nextInt();
    }

    public static int getMoney() {
        Scanner sc = new Scanner(System.in);

        System.out.println("금액을 입력하세요.");

        return sc.nextInt();
    }

    public static int deposit(int balance, int money) {
        return balance + money;
    }

    public static int withdraw(int balance, int money) {
        return balance - money;
    }

    static void main(String[] args) {
        int tryCnt = 0;
        int balance = 0;

        while (true) {
            int password = getPassword();

            if (password == PASSWORD) {
                System.out.println("로그인되었습니다.");
                break;
            }

            tryCnt++;
            if (tryCnt == MAX_TRY) {
                System.out.println("비밀번호를 " + MAX_TRY + "회 틀려 종료합니다.");
                return;
            }

            System.out.println("비밀번호가 틀렸습니다. (남은 기회 : " + (MAX_TRY - tryCnt) + "번)");

        }

        while (true) {
            printMenu();
            int choice = getChoice();
            int money = 0;

            switch (choice) {
                case 1:
                    money = getMoney();
                    if (money <= 0) {
                        System.out.println("0원보다 큰 금액을 입력해 주세요.");
                    }
                    else {
                        balance = deposit(balance, money);
                        System.out.println(money + "원이 입금되었습니다.");
                    }
                    break;
                case 2:
                    money = getMoney();
                    if (money <= 0) {
                        System.out.println("0원보다 큰 금액을 입력해 주세요.");
                    }
                    else if (money > balance) {
                        System.out.println("잔액이 부족합니다.");
                    }
                    else {
                        balance = withdraw(balance, money);
                        System.out.println(money + "원이 출금되었습니다.");
                    }
                    break;
                case 3:
                    System.out.printf("현재 잔액은 %d원입니다.\n", balance);
                    break;
                case 4:
                    System.out.println("이용해 주셔서 감사합니다.");
                    return;
                default:
                    System.out.println("잘못 누르셨습니다.");
            }
        }

    }
}
