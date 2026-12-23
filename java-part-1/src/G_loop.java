import java.util.Scanner;

public class G_loop {
    public static void exam1()
    {
        for (int i = 0; i < 10; i++)
        {
            System.out.println("count : " + i);
        }
    }

    public static void exam2()
    {
        for (int i = 1; i < 10; i++)
        {
            System.out.printf("2 * %d = %d\n", i, 2 * i);
        }
    }

    public static void exam3()
    {
        for (int i = 1; i <= 3; i++)
        {
            System.out.println("i = " + i);
            for (int j = 3; j > 0; j--)
                System.out.println("j = " + j);
        }
    }

    public static void practice1()
    {
        System.out.println("=== 구구단을 외자 ===");
        for (int dan = 2; dan < 10; dan++) {
            System.out.printf("=== %d단 ===\n", dan);
            for (int j = 1; j < 10; j++)
                System.out.printf("%d * %d = %d\n", dan, j, dan * j);
        }
    }

    public static void exam4(){
        for (int i = 1; i <= 100; i++){
            if (i % 2 != 0)
                continue;
            System.out.println(i);
        }
    }

    public static void practice2(){
        for (int i = 1; i <= 100; i++) {
            if (i % 2 == 0)
                continue;

            System.out.println(i);
        }
    }

    public static void exam5(){
        for (int i = 1; i <= 100; i++){
            if (i > 30)
                break;

            System.out.println(i);
        }
    }

    public static void exam6(){
        for (int i = 0; i < 3; i++){
            System.out.println("첫 번째 루프 : " + i);
            for (int j = 0; j < 3; j++){
                System.out.println("두 번째 루프 : " + j);
                for (int k = 0; k < 3; k++){
                    System.out.println("세 번째 루프 : " + k);
                }
            }
        }
    }

    public static void exam7() {
        int i = 0;

        /*
        for (; i < 3; i++) {
            System.out.println(i);
        }
         */

        for (; i<3;) {
            System.out.println(i++);
        }
    }

    public static void exam8() {
        int i = 0;
        for(;;) {
            if (i > 10) break;
            System.out.println(++i);
        }
    }

    public static void exam9() {
        int i = 0;
        for (;true;) {
            System.out.println(i++);
        }
    }

    public static void exam10() {
        for (int i = 9; i >= 0; i--) {
            System.out.println(i);
        }
    }

    public static void practice3() {
        for (int dan = 9; dan >= 2; dan--) {
            System.out.println("=== " + dan + "단 ===");

            for (int i = 9; i >= 1; i--) {
                System.out.printf("%d * %d = %d\n", dan, i, dan * i);
            }
        }
    }

    public static void exam11() {
        int count = 1;
        while (count <= 10) {
            System.out.println("count = " + count);
            count++;
        }
    }

    public static void practice4() {
        System.out.println("구구단 2단 출력");
        int i = 1;
        while (i < 10)
            System.out.printf("%d * %d = %d\n", 2, i, 2 * i++);

    }

    public static void practice5() {
        System.out.println("=== 구구단을 외자 ===");
        int dan = 2;

        while (dan <= 9) {
            int num = 1;

            System.out.println(dan + "단");
            while (num <= 9)
                System.out.printf("%d * %d = %d\n", dan, num, dan * num++);
            dan++;
        }
    }

    public static void exam12() {
        int i = 3;
        while (true) {
            if (i == 0) break;
            System.out.println(i--);
        }
    }

    public static void exam13() {
        int i = 10;
        while (--i > 0) {
            System.out.println(i);
        }

        System.out.println("====");

        i = 10;
        while (i-- > 0) {
            System.out.println(i);
        }
    }

    public static void practice6() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("정수 입력 > ");
            int num = sc.nextInt();
            int total = 0;

            if (num == 0)
                break;

            for (; num > 0; num--)
                total += num;

            System.out.println("결과는 " + total);

        }
    }

    public static void practice7() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("몇단인지 입력 > ");
            int dan = sc.nextInt();

            if (dan == 0)
                break;

            System.out.println("=== " + dan + "단 ===");

            for (int i = 1; i <= 9; i++)
                System.out.printf("%d * %d = %d\n", dan, i, dan * i);
        }
    }

    public static void practice8() {
        int i = 1;

        while (i++ <= 10) {
            if (i % 2 == 0)
                System.out.println(i);
        }
    }

    // do - while문 : 한 번은 무조건 수행 do {} while ()
    public static void exam14() {
        int i = 0;

        while (i != 0) {
            System.out.println("while문입니다.");
        }

        do {
            System.out.println("do-while문입니다.");
        } while (i != 0);
    }

    static void main(String[] args)
    {
        exam14();
    }
}
