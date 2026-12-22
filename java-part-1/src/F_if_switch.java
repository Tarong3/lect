import java.util.Scanner;

public class F_if_switch {
    public static void exam1()
    {
        int score = 90;

        if (score >= 90)
        {
            System.out.println("A학점입니다.");

        }
    }

    public static void exam2()
    {
        int score = 9;

        if (score >= 90)
            System.out.println("합격입니다");
        else
            System.out.println("불합격입니다");
    }

    public static void exam3()
    {
        System.out.println("점수를 입력하세요 : ");
        Scanner sc = new Scanner(System.in);
        int score = sc.nextInt();

        if (score >= 90)
            System.out.println("A학점입니다.");
        else if (score >= 80)
            System.out.println("B학점입니다.");
        else if (score >= 70)
            System.out.println("C학점입니다.");
        else if (score >= 60)
            System.out.println("D학점입니다.");
        else
            System.out.println("F학점입니다.");
    }

    public static void exam4()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("챔피언을 고르세요.");
        System.out.println("[1] 바루스 / [2] 진 / [3] 카이사");
        int menuNum = sc.nextInt();

        switch (menuNum)
        {
            case 1:
                System.out.println("바루스 괜찮네");
                break;
            case 2:
                System.out.println("진 좋다");
                break;
            case 3:
                System.out.println("카이사만큼은!!!");
                break;
            default:
                System.out.println("아 왜 닷지해");
        }
    }

    public static char getGrade(int score)
    {
        if (score >= 90)
            return 'A';
        else if (score >= 80)
            return 'B';
        else if (score >= 70)
            return 'C';
        else
            return 'F';
    }

    public static void practice1()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("종엽아 시험 몇점 맞았니?");
        int score = sc.nextInt();

        char grade = getGrade(score);

        switch (grade) {
            case 'A':
                System.out.println("A네! 잘 봤구나");
                break;
            case 'B':
                System.out.println("B도 나쁘지 않지 종엽아 괜찮아");
                break;
            case 'C':
                System.out.println("C는 좀 그렇네 종엽아.. 좀 열심히 하자");
                break;
            default:
                System.out.println("아빠도 이제 한계다. 나가 살아라");
        }
    }

    public static void exam6()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("1~12월 중 하나를 입력하세요.");
        int month = sc.nextInt();

        switch (month)
        {
            case 1:
            case 2:
            case 3:
                System.out.println("1분기입니다");
                break;
            case 4:
            case 5:
            case 6:
                System.out.println("2분기입니다");
                break;
            case 7:
            case 8:
            case 9:
                System.out.println("3분기입니다");
                break;
            case 10:
            case 11:
            case 12:
                System.out.println("4분기입니다");
                break;
            default:
                System.out.println("눈앞의 동물을 무서워하지 마십시오. 컴퓨터를 종료하십시오. 거울을 봐서는 안 됩니다.");
        }

    }

    static void main(String[] args) {
        exam4();
    }
}
