public class ArrayQueue {
    private int[] data;
    private int front;    // index of the oldest element
    private int rear;     // index of the newest element
    private int size;     // current number of elements
    private int capacity;

    public ArrayQueue(int capacity) {
        this.capacity = capacity;
        this.data = new int[capacity];
        this.front = 0;
        this.rear = -1;
        this.size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == capacity;
    }

    public int size() {
        return size;
    }

    public void enqueue(int x) {
        if (isFull()) {
            System.out.println("Queue Overflow: cannot enqueue " + x);
            return;
        }
        rear = (rear + 1) % capacity; // wrap around when reaching the end
        data[rear] = x;
        size++;
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("Queue Underflow: cannot dequeue");
            return Integer.MIN_VALUE; // sentinel value to indicate error
        }
        int value = data[front];
        front = (front + 1) % capacity; // wrap around when reaching the end
        size--;
        return value;
    }

    public int peek() {
        if (isEmpty()) {
            System.out.println("Queue is empty: nothing to peek");
            return Integer.MIN_VALUE; // sentinel value to indicate error
        }
        return data[front];
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Queue: [empty]");
            return;
        }
        System.out.print("Queue (front -> rear): ");
        for (int i = 0; i < size; i++) {
            int index = (front + i) % capacity; // follow circular order
            System.out.print(data[index]);
            if (i < size - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}