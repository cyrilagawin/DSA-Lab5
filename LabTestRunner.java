public class LabTestRunner {

    private static final int UNDERFLOW_SENTINEL = Integer.MIN_VALUE;

    public static void main(String[] args) {
        System.out.println("=== LAB 5 TEST HARNESS ===");
        testStack();
        testQueue();
        System.out.println("\nALL TEST CASES PASSED.");
    }

    private static void testStack() {
        System.out.println("\n--- Testing ArrayStack (LIFO) ---");
        ArrayStack stack = new ArrayStack(3);

        // 1. Empty underflow
        System.out.println("[Case 1] Pop/peek from empty stack:");
        assert stack.isEmpty() : "Expected stack to be empty initially";
        int emptyPop = stack.pop();
        int emptyPeek = stack.peek();
        System.out.println("  pop()=" + emptyPop + ", peek()=" + emptyPeek);
        assert emptyPop == UNDERFLOW_SENTINEL : "Expected Integer.MIN_VALUE on empty pop";
        assert emptyPeek == UNDERFLOW_SENTINEL : "Expected Integer.MIN_VALUE on empty peek";

        // 2. Push then inspect (peek & display)
        System.out.println("[Case 2] Push 10, 20 then inspect:");
        stack.push(10);
        stack.push(20);
        stack.display();
        int topVal = stack.peek();
        System.out.println("  peek()=" + topVal);
        assert topVal == 20 : "Expected peek 20";
        assert !stack.isEmpty() && !stack.isFull() : "Expected partial stack state";

        // 3. Fill to capacity & attempt overflow
        System.out.println("[Case 3] Push 30 to fill capacity, then push 40 (overflow):");
        stack.push(30);
        assert stack.isFull() : "Expected stack to be full";
        stack.display();
        stack.push(40); // Should report overflow and not corrupt state
        assert stack.peek() == 30 : "Expected top to remain 30 after overflow attempt";

        // 4. Drain all items in LIFO order
        System.out.println("[Case 4] Drain all items (expect 30, 20, 10):");
        int[] expectedOrder = {30, 20, 10};
        for (int expected : expectedOrder) {
            int actual = stack.pop();
            System.out.println("  popped=" + actual + " (expected " + expected + ")");
            assert actual == expected : "Expected " + expected + " but got " + actual;
        }
        assert stack.isEmpty() : "Expected stack to be empty after draining";
        stack.display();
    }

    private static void testQueue() {
        System.out.println("\n--- Testing ArrayQueue (FIFO) ---");
        ArrayQueue queue = new ArrayQueue(3);

        // 1. Empty underflow
        System.out.println("[Case 1] Dequeue/peek from empty queue:");
        assert queue.isEmpty() : "Expected queue to be empty initially";
        int emptyDequeue = queue.dequeue();
        int emptyPeek = queue.peek();
        System.out.println("  dequeue()=" + emptyDequeue + ", peek()=" + emptyPeek);
        assert emptyDequeue == UNDERFLOW_SENTINEL : "Expected Integer.MIN_VALUE on empty dequeue";
        assert emptyPeek == UNDERFLOW_SENTINEL : "Expected Integer.MIN_VALUE on empty peek";

        // 2. Enqueue then inspect (peek & display)
        System.out.println("[Case 2] Enqueue 100, 200 then inspect:");
        queue.enqueue(100);
        queue.enqueue(200);
        queue.display();
        int frontVal = queue.peek();
        System.out.println("  peek()=" + frontVal);
        assert frontVal == 100 : "Expected front peek 100";
        assert !queue.isEmpty() && !queue.isFull() : "Expected partial queue state";

        // 3. Fill to capacity & attempt overflow
        System.out.println("[Case 3] Enqueue 300 to fill capacity, then enqueue 400 (overflow):");
        queue.enqueue(300);
        assert queue.isFull() : "Expected queue to be full";
        queue.display();
        queue.enqueue(400); // Should report overflow
        assert queue.peek() == 100 : "Expected front to remain 100 after overflow attempt";

        // 4. Partial dequeue + circular wrap-around enqueue + full FIFO drain
        System.out.println("[Case 4] Dequeue 100, enqueue 400 (wrap), then drain all (expect 200, 300, 400):");
        int firstOut = queue.dequeue();
        assert firstOut == 100 : "Expected 100 first";
        queue.enqueue(400);
        queue.display();

        int[] expectedOrder = {200, 300, 400};
        for (int expected : expectedOrder) {
            int actual = queue.dequeue();
            System.out.println("  dequeued=" + actual + " (expected " + expected + ")");
            assert actual == expected : "Expected " + expected + " but got " + actual;
        }
        assert queue.isEmpty() : "Expected queue to be empty after draining";
        queue.display();
    }
}