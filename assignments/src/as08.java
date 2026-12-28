public class as08 {
    static int SORT_COUNT = 0;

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

    public static int[] copyArray(int[] intArray) {
        int[] copyArray = new int[intArray.length];

        for (int i = 0; i < copyArray.length; i++) {
            copyArray[i] = intArray[i];
        }

        return copyArray;
    }

    public static void sortArray(int[] intArray, int stdNum) {
        if (stdNum == intArray.length - 1) {
            return;
        }

        int minIdx = stdNum;

        for (int i = stdNum; i < intArray.length - 1; i++) {
            SORT_COUNT++;

            if (intArray[i + 1] <= intArray[minIdx]) {
                minIdx = i + 1;
            }
        }

        int temp = intArray[stdNum];
        intArray[stdNum] = intArray[minIdx];
        intArray[minIdx] = temp;
    }

    public static void printSort(int[] array) {
        int[] copyArray = copyArray(array);

        System.out.print("원본 : ");
        printIntArr(array);

        for (int i = 0; i < copyArray.length - 1; i++) {
            sortArray(copyArray, i);
            System.out.printf("%d회전 : ", (i + 1));
            printIntArr(copyArray);
        }

        System.out.printf("비교 횟수 : %d\n", SORT_COUNT);
    }

    static void main(String[] args) {
        int[] array = {5, 3, 8, 1, 9, 2};

        printSort(array);

        System.out.print("정렬 후 원본 : ");
        printIntArr(array);
    }
}
