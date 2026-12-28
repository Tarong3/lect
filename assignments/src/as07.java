import java.util.Random;
import java.util.Scanner;

public class as07 {
    static final Scanner sc = new Scanner(System.in);
    static final int[] scores = {85, 92, 78, 64, 99, 71, 88};
    static final int[] dice = {1, 2, 3, 4, 5, 6};
    static final int ROLL = 1000;

    static final Random rand = new Random();

    public static void printIntArr(int[] intArray) {
        System.out.print("[");
        for (int i = 0; i < intArray.length; i++) {
            if (i >= intArray.length - 1) {
                System.out.printf("%d]\n", intArray[i]);
                break;
            }

            System.out.printf("%d, ", intArray[i]);
        }
    }

    public static int getSum(int[] intArray) {
        int sum = 0;

        for (int i = 0; i < intArray.length; i++) {
            sum += intArray[i];
        }

        return sum;
    }

    public static double getAvg(int[] intArray) {
        double avg = 0;

        return (double)getSum(intArray) / intArray.length;
    }

    public static int getMaxIdx(int[] intArray) {
        int maxIdx = 0;

        for (int i = 0; i < intArray.length; i++) {
            if (intArray[i] >= intArray[maxIdx])
                maxIdx = i;
        }

        return maxIdx;
    }

    public static int getMinIdx(int[] intArray) {
        int minIdx = 0;

        for (int i = 0; i < intArray.length; i++) {
            if (intArray[i] <= intArray[minIdx])
                minIdx = i;
        }

        return minIdx;
    }

    public static int getOverAvg(int[] intArray) {
        double avg = getAvg(intArray);
        int overAvg = 0;

        for (int i = 0; i < intArray.length; i++) {
            if (intArray[i] >= avg)
                overAvg++;
        }

        return overAvg;
    }

    public static int[] rollDice() {
        int[] rollResult = {0, 0, 0, 0, 0, 0};
        int dice = 0;

        for (int i = 0; i < ROLL; i++) {
            dice = rand.nextInt(6);
            rollResult[dice]++;
        }

        return rollResult;
    }
    public static void printScoresInfo(int[] scores) {
        System.out.print("점수 : ");
        printIntArr(scores);
        System.out.printf("합계 : %d\n", getSum(scores));
        System.out.printf("평균 : %.2f\n", getAvg(scores));
        System.out.printf("최고점 : %d (%d번)\n", scores[getMaxIdx(scores)], getMaxIdx(scores));
        System.out.printf("최저점 : %d (%d번)\n", scores[getMinIdx(scores)], getMinIdx(scores));
        System.out.printf("평균 이상 : %d명\n\n", getOverAvg(scores));
    }

    public static void printRollResult(int[] rollResult) {
        System.out.printf("주사위 %d번 굴리기\n", getSum(rollResult));

        for (int i = 0; i < dice.length; i++) {
            System.out.printf("%d : %d번 ", (i + 1), rollResult[i]);
            for (int j = 0; j < (rollResult[i] / 10); j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        System.out.printf("합계 : %d번", getSum(rollResult));
    }

    static void main(String[] args) {
        printScoresInfo(scores);

        printRollResult(rollDice());
    }
}
