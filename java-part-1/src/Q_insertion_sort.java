public class Q_insertion_sort {
    static int SORT_CNT = 0;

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

    public static void insertionSort(int[] arr) {
        SORT_CNT = 0;

        for (int i = 1; i < arr.length; i++) {
            int j = i - 1;
            int key = arr[i];

            while (j >= 0) {
                SORT_CNT++;

                if (arr[j] > key) {
                    arr[j + 1] = arr[j]; // 뒤로 한 칸 밀기
                    j--;
                }
                else {
                    break;
                }

                arr[j + 1] = key;
            }

            System.out.printf("%d회차 : ", i);
            printArray(arr);
        }

        System.out.println("비교 횟수 : " + SORT_CNT);
    }

    public static void run(int[] origin) {
        System.out.print("원본 : ");
        printArray(origin);

        int[] copied = copyArray(origin);
        insertionSort(copied);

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
