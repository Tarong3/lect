public class Q_bubble_sort {

    public static void printArray(int[] arr) {

        System.out.print("[");

        for ( int i = 0; i < arr.length; i++ ) {
            System.out.print(arr[i]);
            if ( i < arr.length - 1 ) {
                System.out.print(", ");
            }
        }

        System.out.println("]");

    }

    public static int[] copyArray(int[] arr) {

        int[] copied = new int[arr.length];

        for ( int i = 0; i < arr.length; i++ ) {
            copied[i] = arr[i];
        }

        return copied;
    }

    // * 버블 정렬
    // 옆 칸끼리 비교해서 큰 값을 뒤로 보낸다.
    // 한 회전이 끝나면 가장 큰 값이 맨 뒤로 고정된다.
    // 한 회전 동안 스왑이 한 번도 없었다면 이미 정렬된 것 -> 바로 멈춘다.
    public static void bubbleSort(int[] arr) {

        for ( int i = 0; i < arr.length - 1; i++ ) {
            boolean swapped = false;
            for ( int j = 0; j < arr.length - 1 - i; j++ ) {

                if ( arr[j] > arr[j + 1] ) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;
                }

            }

            if ( !swapped ) {
                break;
            }

        }

    }

    public static void run(int[] origin) {

        System.out.println("[원본]");
        printArray(origin);

        System.out.println("[정렬]");
        int[] copied = copyArray(origin);
        bubbleSort( copied );
        printArray( copied );

    }

    static void main(String[] args) {
        run(new int[]{5, 3, 8, 1, 9, 2});
        run(new int[]{1, 2, 3, 5, 8, 9});
        run(new int[]{9, 8, 5, 3, 2, 1});
    }
}
