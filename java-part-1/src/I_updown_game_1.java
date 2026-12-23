import java.util.Random;
import java.util.Scanner;

public class I_updown_game_1 {
    /*
        == 요구사항 ==
        1 ~ 100 랜덤 정답을 정한다.
        입력값이 작으면 UP, 크면 DOWN, 같으면 같다.
        맞힐 때까지 반복하고, 시도 횟수를 알려준다.
     */



    static void main(String[] args) {
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);

        int answer = rand.nextInt(100) + 1;
        int count = 0; // 시도 횟수

        System.out.println("숫자를 맞혀보세요 (1 ~ 100)");

        while (true) {
            System.out.print("입력 > ");

            // 숫자가 아닌 입력 막기
            if (!sc.hasNextInt()) {
                System.out.println("숫자만 입력해 주세요.");
                sc.next(); // 잘못된 입력이 버퍼에 남아있기 때문에 next()로 꺼내서 버림

                continue;
            }

            int guess = sc.nextInt();

            if (guess > 100 || guess < 1) {
                System.out.println("1부터 100까지의 정수를 입력해 주세요.");
                continue;
            }

            count++;
            if (guess == answer) {
                System.out.println("정답입니다! " + count + "번 만에 맞혔습니다.");
                break;
            }
            else if (guess > answer) {
                System.out.println("DOWN! 더 작은 숫자를 입력해 주세요.");
            }
            else if (guess < answer) {
                System.out.println("UP! 더 큰 숫자를 입력해 주세요.");
            }
        }
    }
}
