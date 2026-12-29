public class Q_selection_sort {
    static int sortCnt = 0;

    public static void printArray(int[] arr) {
        System.out.print("[");

        for (int i = 0; i < arr.length - 1; i++) {
            System.out.printf("%d, ", arr[i]);
        }

        System.out.printf("%d]\n", arr[arr.length - 1]);
    }

    public static int[] copyArray(int[] arr) {
        int[] copy = new int[arr.length];

        for (int i = 0; i < arr.length; i++) {
            copy[i] = arr[i];
        }

        return copy;
    }

    public static void selectionSort(int[] arr) {
        sortCnt = 0;

        for (int i = 0; i < arr.length - 1; i++) {
            int minIdx = i;

            for (int idx = i + 1; idx < arr.length; idx++) {
                sortCnt++;

                if (arr[idx] < arr[minIdx]) {
                    minIdx = idx;
                }
            }

            int temp = arr[i];
            arr[i] = arr[minIdx];
            arr[minIdx] = temp;

            System.out.printf("%d회차 : ", (i + 1));
            printArray(arr);
        }

        System.out.println("비교 횟수 : " + sortCnt);
    }

    public static void run(int[] origin) {
        System.out.print("원본 : ");
        printArray(origin);

        int[] copied = copyArray(origin);
        selectionSort(copied);

        System.out.print("정렬 후 원본 : ");
        printArray(origin);
        System.out.println();
    }

    static void main(String[] args) {
        run(new int[]{5, 3, 8, 1, 9, 2});
        run(new int[]{1, 2, 3, 5, 8, 9});
        run(new int[]{9, 8, 5, 3, 2, 1});
    }
}
