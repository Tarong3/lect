public class E_operator {
    public static void exam1()
    {
        int a = 10;
        int b = 4;

        System.out.printf("%d + %d = %d\n", a, b, a + b);
        System.out.printf("%d - %d = %d\n", a, b, a - b);
        System.out.printf("%d * %d = %d\n", a, b, a * b);
        System.out.printf("%d / %d = %f\n", a, b, (float)a / b);
        System.out.printf("%d %% %d = %f\n", a, b, (float)a % b);
    }

    public static void exam2()
    {
        int i = 5;
        System.out.println("=== 증강 ===");
        System.out.println("전위형 : " + ++i);
        System.out.println(i);
        System.out.println("후위형 : " + i++);
        System.out.println(i);

        i = i + 1;
        i += 1;
        System.out.println("i = " + i);

        i = 5;
        System.out.println("=== 증강 ===");
        System.out.println("전위형 : " + --i);
        System.out.println(i);
        System.out.println("후위형 : " + i--);
        System.out.println(i);

        i = i - 1;
        i -= 1;
        System.out.println("i = " + i);

    }

    public static void exam3()
    {
        System.out.printf("10 == 10.0f \t %b \n", 10 == 10.0f);
        System.out.printf("'0' == 0 \t %b \n", '0' == 0);
        System.out.printf("'A' == 65 \t %b \n", 'A' == 65);
        System.out.printf("'A' > 'B' \t %b \n", 'A' > 'B');
        System.out.printf("'A' + 1 != 'B' \t %b \n", 'A' + 1 != 'B');

    }

    public static void exam4()
    {
        String str1 = new String("Hello");
        String str2 = new String("Hello");
        System.out.println(str1 == str2);
        // &456 (주소) -> Hello -> str1
        // &123 (주소) -> Hello -> str2


        String str3 = "Hello";
        String str4 = "Hello";
        System.out.println(str3 == str4);
        // 문자열 비교는 역시 equals!
        System.out.println(str1.equals(str2));
        // &123 -> Hello -> str3
        // &123 -> Hello -> str4 (같은 주소)

    }

    public static void exam5()
    {
        boolean a = true;
        boolean b = false;
        boolean c = true;

        System.out.println("a && b : " + (a && b));
        System.out.println("c && a : " + (c && a));
        System.out.println("a || b : " + (a || b));
        System.out.println("!a : " + !a);

    }

    static void main(String[] args) {
        exam5();
    }
}
