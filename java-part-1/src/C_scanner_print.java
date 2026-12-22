import java.util.Scanner;

public class C_scanner_print {
    static void main(String[] args) {
        String name = "홍길동";
        System.out.printf("이름 : %s\n", name);

        int age = 20;
        System.out.printf("나이 : %d\n", age);

        System.out.println("당신의 이름은?");
        Scanner sc = new Scanner(System.in);
        String userName = sc.nextLine();
        System.out.printf("제 이름은 %s입니다.\n", userName);

        System.out.println("당신의 나이는?");
        int userAge = sc.nextInt();
        System.out.printf("제 나이는 %d세입니다.\n", userAge);


    }
}
