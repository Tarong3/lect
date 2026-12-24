import java.util.Scanner;

public class as02 {
    public void main()
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("============== 자판기 ==============");

        int money = 0;

        while (true)
        {
            System.out.println("[1] 콜라(500) / [2] 사이다(500) / [3] 환타(300) / [4] 물(200) / [5] 돈 넣기 / [6] 종료");
            System.out.printf("현재 금액 : %d\n", money);
            System.out.println("====================================");
            System.out.println("원하는 메뉴를 선택하시오.");
            int menu = sc.nextInt();

            switch (menu)
            {
                case 1:
                    money = buy(money, 500, "콜라가");
                    break;
                case 2:
                    money = buy(money, 500, "사이다가");
                    break;
                case 3:
                    money = buy(money, 300, "환타가");
                    break;
                case 4:
                    money = buy(money, 200, "물이");
                    break;
                case 5:
                    System.out.println("돈을 넣으시오.");
                    money += sc.nextInt();
                    break;
                case 6:
                    System.out.println("잔돈 " + money + "원이 반환되었습니다.");
                    return;
                default:
                    System.out.println("잘못된 메뉴입니다.");
            }

            System.out.println();
        }
    }

    public static int buy(int money, int price, String drink)
    {
        if (money < price)
        {
            System.out.println("잔돈이 부족합니다.");
            return money;
        }
        else
        {
            System.out.println(drink + " 나왔습니다.");
        }

        money -= price;

        return money;
    }
}
