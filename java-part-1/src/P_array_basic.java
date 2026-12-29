import java.util.Random;

public class P_array_basic {
    // 점수 배열의 합계, 평균, 최고점, 최저점, 평균 이상 인원
    // 주사위를 1000번 굴려 눈마다 몇 번 나왔는지 센다.
    static final int DICE_ROLLS = 150;

    public static void printArray(int[] intArray) {
        System.out.print("[");

        for (int i = 0; i < intArray.length - 1; i++) {
            System.out.printf("%d, ", intArray[i]);
        }

        System.out.printf("%d]\n", intArray[intArray.length - 1]);
    }

    public static int sum(int[] intArray) {
        int sum = 0;

        for (int i = 0; i < intArray.length; i++)
            sum += intArray[i];

        return sum;
    }

    public static double average(int[] intArray) {
        return (double) sum(intArray) / intArray.length;
    }

    public static int maxIndex(int[] intArray) {
        int maxIdx = 0;
        if (intArray.length == 1)
            return maxIdx;

        for (int i = 1; i < intArray.length; i++) {
            if (intArray[i] > intArray[maxIdx]) {
                maxIdx = i;
            }
        }

        return maxIdx;
    }

    public static int minIndex(int[] intArray) {
        int minIdx = 0;
        if (intArray.length == 1)
            return minIdx;

        for (int i = 1; i < intArray.length; i++) {
            if (intArray[i] < intArray[minIdx]) {
                minIdx = i;
            }
        }

        return minIdx;
    }

    public static int countAbove(int[] intArray, double std) {
        int cnt = 0;

        for (int i = 0; i < intArray.length; i++) {
            if (intArray[i] >= std) {
                cnt++;
            }
        }

        return cnt;
    }

    public static int[] rollDice(int times) {
        Random rand = new Random();

        int[] count = new int[7];

        for (int i = 0; i < times; i++) {
            int dice = rand.nextInt(6) + 1;
            count[dice]++;
        }

        return count;
    }

    public static void printDice(int[] count) {
        for (int i = 1; i < count.length; i++) {
            System.out.print(i + " : " + count[i] + "번 ");
            for (int j = 0; j < count[i] / 10; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void main(String[] args) {
        int[] scores = {85, 92, 78, 64, 99, 71, 88};

        System.out.println("점수");
        printArray(scores);

        double avg = average(scores);
        System.out.println("합계 : " + sum(scores));
        System.out.printf("평균 : %.2f\n", avg);

        int maxIdx = maxIndex(scores);
        int minIdx = minIndex(scores);
        System.out.println("최고점 : " + scores[maxIdx] + " (" + maxIdx + ")");
        System.out.println("최저점 : " + scores[minIdx] + " (" + minIdx + ")");
        System.out.println("평균 이상 : " + countAbove(scores, avg) + "명");

        int[] count = rollDice(DICE_ROLLS);
        printDice(count);

        System.out.println("합계 : " + sum(count) + "번");
    }
}
