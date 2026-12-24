import java.util.Random;
import java.util.Scanner;

public class as01 {
    static void main(String[] args) {
        Random rand = new Random();
        int answer = rand.nextInt(100) + 1;
        int number = 0;
        int count = 0;

        System.out.println("숫자를 맞혀보세요! (1 ~ 100)");
        Scanner sc = new Scanner(System.in);

        while (true)
        {
            count++;
            System.out.printf("입력 > ");
            number = sc.nextInt();

            if (number > 100 || number < 1)
            {
                System.out.println("범위 내의 수를 골라 주세요.");
                count--;
            }
            else if (number == answer)
            {
                System.out.printf("정답입니다! %d번 만에 맞혔어요.\n", count);
                break;
            }
            else if (number < answer)
                System.out.println("UP! 더 큰 수입니다.");
            else if (number > answer)
                System.out.println("DOWN! 더 작은 수입니다.");
        }

    }
}
