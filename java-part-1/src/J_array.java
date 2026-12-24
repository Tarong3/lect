// * 배열
// 같은 타입의 여러 변수를 하나의 묶음으로 다루는 것
// 변수와 달리 배열은 각 저장공간이 연속적으로 배치되어 있다.

// - 주소 간격 = 요소 타입의 크기 (int는 4byte라서 4씩 차이난다)
// int[] scores = new int[3];
// &1 -> &5 -> &9

// * 배열의 생성
// 타입[] 변수이름 = new 타입[길이]
// 배열의 첫 번째 주소를 알면 나머지 주소를 알 수 있다.

public class J_array {
    public static void exam1() {
        int[] scores = new int[3];

        scores[0] = 10;
        scores[1] = 20;
        scores[2] = 30;

        System.out.println(scores);

        System.out.println(scores[0]);
        System.out.println(scores[1]);
        System.out.println(scores[2]);

    }

    public static void exam2() {
        int[] scores = {10, 20, 30};
        System.out.println("length : " + scores.length);

        for (int i = 0; i < scores.length; i++)
            System.out.printf("scores[%d] = %d\n", i, scores[i]);

    }

    public static void exam3() {
        int[] scores = new int[3];

        for (int i = 0; i < scores.length ; i++)
            scores[i] = (i + 1) * 10;

        for (int score : scores)
            System.out.println(score);
    }

    public static void exam4() {
        char[] chars = {'a', 'b', 'c', 'd'};

        int len = chars.length;

        for (int i = len - 1; i >= 0; i--) {
            System.out.println(i + " : " + chars[i]);
        }
    }

    public static void exam5() {
        char[] chars = {'a', 'b', 'c', 'd'};

        for (char c : chars) {
            System.out.println(c);
        }
    }

    public static void exam6() {
        String[] words = {"apple", "banana", "orange"};

        for (String w : words) {
            System.out.println(w);
        }
    }

    // Call by Value, Call by Reference
    public static void exam7() {
        int[] scores = {10, 20, 30};
        int num = 20;

        for (int i = 0; i <= scores.length - 1; i++) {
            System.out.println(scores[i]);
        }

        exam7_sub(scores, num);

        System.out.println("========");

        for (int i = 0; i <= scores.length - 1; i++) {
            System.out.println(scores[i]);
        }

        System.out.println("========");
        System.out.println(num);
    }

    // Call by Value : int num -> 기본형 90
    // Call by Reference : int[] -> new -> 참조형 (주소를 담고 있다)
    public static void exam7_sub(int[] scores, int num) {
        scores[1] = 90;
        num = 90;
    }

    // 스왑(swap) : 두 저장공간의 값을 서로 바꾸기
    // a = b; b = a; 처럼 바로 바꾸면 a의 원래 값이 사라진다.
    // -> 임시 변수(temp)에 잠깐 맡겨 두고 바꾼다.
    public static void exam8() {
        int a = 10;
        int b = 20;

        int temp = a;
        a = b;
        b = temp;
        System.out.println(a + " : " + b);

        int[] nums = {1, 2, 3, 4, 5};

        temp = nums[0];
        nums[0] = nums[4];
        nums[4] = temp;

        for (int i = 0; i < nums.length; i++) {
            System.out.printf("nums[%d] = %d\n", i, nums[i]);
        }

        System.out.println("===================");

        int[] arr = {1, 2, 3, 4, 5};

        // 배열의 앞뒤를 반전시킴.
        for (int i = 0; i < arr.length / 2; i++) {
            temp = arr[i];
            arr[i] = arr[arr.length - 1 - i];
            arr[arr.length - 1 - i] = temp;
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.printf("arr[%d] = %d\n", i, arr[i]);
        }
    }

    static void main(String[] args) {
        exam8();
    }
}
