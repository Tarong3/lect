public class as09 {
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

    public static boolean sortArray(int[] intArray, int stdNum) {
        int temp = 0;
        boolean swap = false;

        for (int i = 0; i < intArray.length - stdNum; i++) {
            SORT_COUNT++;

            if (intArray[i] > intArray[i + 1]) {
                temp = intArray[i];
                intArray[i] = intArray[i + 1];
                intArray[i + 1] = temp;

                swap = true;
            }
        }

        return swap;
    }

    public static void printSort(int[] intArray) {
        SORT_COUNT = 0;
        int stdNum = 1;

        System.out.print("원본 : ");
        printIntArr(intArray);

        int[] copyArray = copyArray(intArray);

        while (true) {
            boolean swap = sortArray(copyArray, stdNum);
            System.out.printf("%d회전 : ", (stdNum));
            printIntArr(copyArray);

            if (!swap || stdNum == copyArray.length - 1)
                break;

            stdNum++;
        }

        System.out.println("비교 횟수 : " + SORT_COUNT);
        System.out.print("정렬 후 원본 : ");
        printIntArr(intArray);
    }

    static void main(String[] args) {
        int[] array1 = {5, 3, 8, 1, 9, 2};
        int[] array2 = {1, 2, 3, 5, 8, 9};
        int[] array3 = {9, 8, 5, 3, 2, 1};
        int[] array4 = {1, 2, 3, 4, 5, 7, 6};

        printSort(array1);
        printSort(array2);
        printSort(array3);
        printSort(array4);
    }
}
