public class S_stack {
    static final int SIZE = 5;

    static int[] stack = new int[SIZE];
    static int top = 0;

    public static void push(int value) {
        if (top == SIZE) {
            System.out.println("스택이 가득 찼습니다.");
            return;
        }

        stack[top] = value;
        top++;
    }

    public static int pop() {
        if (top == 0) {
            System.out.println("스택이 비어 있습니다.");
            return -1;
        }

        top--;
        return stack[top];
    }

    public static int peek() {
        if (top == 0) {
            System.out.println("스택이 비어 있습니다.");
            return -1;
        }

        return stack[top - 1];
    }

    public static void printStack() {
        for (int i = 0; i < top; i++) {
            System.out.print(stack[i]);

            if (i < top - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
    }

    static void main(String[] args) {
        push(10);
        push(20);
        push(30);
        printStack();
        System.out.println("Pop : " + pop());
        System.out.println("Peek : " + peek());
        push(40);
        push(50);
        push(60);
        printStack();
    }
}
