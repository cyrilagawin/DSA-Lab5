public class ArrayStack {
    private int[] data;
    private int top;
    private int capacity;

    public ArrayStack(int capacity) {
        this.capacity = capacity;
        this.data = new int[capacity];
        this.top = -1; // -1 means the stack is empty
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == capacity - 1;
    }

    public int size() {
        return top + 1;
    }

    public void push(int x) {
        if (isFull()) {
            System.out.println("Stack Overflow: cannot push " + x);
            return;
        }
        top++;
        data[top] = x;
    }

    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow: cannot pop");
            return Integer.MIN_VALUE; // sentinel value to indicate error
        }
        int value = data[top];
        top--;
        return value;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty: nothing to peek");
            return Integer.MIN_VALUE; // sentinel value to indicate error
        }
        return data[top];
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Stack: [empty]");
            return;
        }
        System.out.print("Stack (bottom -> top): ");
        for (int i = 0; i <= top; i++) {
            System.out.print(data[i]);
            if (i < top) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}