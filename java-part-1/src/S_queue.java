public class S_queue {
    // ==== 큐 ====
    // 먼저 넣은 것이 먼저 나온다. (FIFO-First In First Out)
    // 꺼낼 때마다 뒤 값들을 한 칸씩 앞으로 당긴다.

    static final int SIZE = 5;
    static int[] queue = new int[SIZE];
    static int queueCnt = 0;

    static int[] cq = new int[SIZE];
    static int front = 0, rear = 0, cqCnt = 0;

    public static void enqueue(int value) {
        if (queueCnt == SIZE) {
            System.out.println("큐가 가득 찼습니다.");
            return;
        }

        queue[queueCnt++] = value;
    }

    public static int dequeue() {
        if (queueCnt == 0) {
            System.out.println("큐가 비어 있습니다.");
            return -1;
        }

        int value = queue[0];

        for (int i = 0; i < queueCnt - 1; i++) {
            queue[i] = queue[i + 1];
        }

        queueCnt--;

        return value;
    }

    public static void printQueue() {
        for (int i = 0; i < queueCnt; i++) {
            System.out.print(queue[i]);
            if (i < queueCnt - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
    }

    public static void cqEnqueue(int value) {
        if (cqCnt == SIZE) {
            System.out.println("원형 큐가 가득 찼습니다.");
            return;
        }

        cq[rear] = value;
        rear = (rear + 1) % SIZE;

        cqCnt++;
    }

    public static int cqDequeue() {
        if (cqCnt == 0) {
            System.out.println("원형 큐가 비어 있습니다.");
            return -1;
        }

        int value = cq[front];

        front = (front + 1) % SIZE;
        cqCnt--;

        return value;
    }

    public static void printCq() {
        for (int i = 0; i < cqCnt; i++) {
            System.out.print(cq[(front + i) % SIZE]);

            if (i < cqCnt - 1) {
                System.out.print(", ");
            }
        }

        System.out.println();
    }

    static void main(String[] args) {
        System.out.println("==== 큐 ====");
        enqueue(1);
        enqueue(2);
        enqueue(3);
        printQueue();
        System.out.println("dequeue : " + dequeue());
        printQueue();

        System.out.println("==== 원형 큐 ====");
        for (int i = 1; i <= SIZE; i++) {
            cqEnqueue(i);
        }
        System.out.println("cq dequeue : " + cqDequeue());
        System.out.println("cq dequeue : " + cqDequeue());
        cqEnqueue(6);
        cqEnqueue(7);
        printCq();
        System.out.println("cq dequeue : " + cqDequeue());
        printCq();
    }
}

