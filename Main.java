import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    static final int CAPACITY = 5;
    static final String LINE = "==========================================";

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        ArrayStack stack = new ArrayStack(CAPACITY);
        ArrayQueue queue = new ArrayQueue(CAPACITY);

        System.out.println(LINE);
        System.out.println("      LAB 5 - STACK AND QUEUE PROGRAM");
        System.out.println(LINE);
        System.out.println("The stack and the queue can each hold " + CAPACITY + " values.");
        System.out.println();

        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt(input, "Enter your choice: ");
            System.out.println();

            switch (choice) {

                case 1 -> {
                    System.out.println("--- STACK: PUSH ---");
                    int pushValue = readInt(input, "Enter value to push: ");
                    stack.push(pushValue);
                    reportStack(stack);
                }

                case 2 -> {
                    System.out.println("--- STACK: POP ---");
                    if (stack.isEmpty()) {
                        System.out.println("Stack Underflow: stack is empty, cannot pop");
                    } else {
                        int poppedValue = stack.pop();
                        System.out.println("Removed value: " + poppedValue);
                    }
                    reportStack(stack);
                }

                case 3 -> {
                    System.out.println("--- STACK: PEEK ---");
                    if (stack.isEmpty()) {
                        System.out.println("Stack is empty, cannot peek");
                    } else {
                        int topValue = stack.peek();
                        System.out.println("Top value is " + topValue + " and it was not removed.");
                    }
                }

                case 4 -> {
                    System.out.println("--- STACK: CHECK EMPTY ---");
                    System.out.println("Is the stack empty? " + stack.isEmpty());
                }

                case 5 -> {
                    System.out.println("--- STACK: CHECK FULL ---");
                    System.out.println("Is the stack full? " + stack.isFull());
                }

                case 6 -> {
                    System.out.println("--- STACK: DISPLAY ---");
                    stack.display();
                    waitForEnter(input);
                }

                case 7 -> {
                    System.out.println("--- QUEUE: ENQUEUE ---");
                    int enqueueValue = readInt(input, "Enter value to enqueue: ");
                    queue.enqueue(enqueueValue);
                    reportQueue(queue);
                }

                case 8 -> {
                    System.out.println("--- QUEUE: DEQUEUE ---");
                    if (queue.isEmpty()) {
                        System.out.println("Queue Underflow: queue is empty, cannot dequeue");
                    } else {
                        int dequeuedValue = queue.dequeue();
                        System.out.println("Removed value: " + dequeuedValue);
                    }
                    reportQueue(queue);
                }

                case 9 -> {
                    System.out.println("--- QUEUE: PEEK ---");
                    if (queue.isEmpty()) {
                        System.out.println("Queue is empty, cannot peek");
                    } else {
                        int frontValue = queue.peek();
                        System.out.println("Front value is " + frontValue + " and it was not removed.");
                    }
                }

                case 10 -> {
                    System.out.println("--- QUEUE: CHECK EMPTY ---");
                    System.out.println("Is the queue empty? " + queue.isEmpty());
                }

                case 11 -> {
                    System.out.println("--- QUEUE: CHECK FULL ---");
                    System.out.println("Is the queue full? " + queue.isFull());
                }

                case 12 -> {
                    System.out.println("--- QUEUE: DISPLAY ---");
                    queue.display();
                    waitForEnter(input);
                }

                case 0 -> {
                    running = false;
                    System.out.println("Program ended. Goodbye!");
                }

                default -> {
                    System.out.println("Invalid choice. Please enter a number from 0 to 12.");
                    System.out.println("Type 0 to exit the program.");
                }
            }
        }

        input.close();
    }

    static void printMenu() {
        System.out.println(LINE);
        System.out.println("STACK (LIFO)            QUEUE (FIFO)");
        System.out.println(" 1. Push                 7. Enqueue");
        System.out.println(" 2. Pop                  8. Dequeue");
        System.out.println(" 3. Peek                 9. Peek");
        System.out.println(" 4. Is empty?           10. Is empty?");
        System.out.println(" 5. Is full?            11. Is full?");
        System.out.println(" 6. Display             12. Display");
        System.out.println(" 0. Exit");
        System.out.println(LINE);
    }

    static int readInt(Scanner input, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = input.nextInt();
                input.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                input.nextLine();
            }
        }
    }

    static void waitForEnter(Scanner input) {
        System.out.print("Press Enter to return to the menu...");
        input.nextLine();
        System.out.println();
    }

    static void reportStack(ArrayStack stack) {
        System.out.println("The stack now holds " + stack.size() + " of " + CAPACITY + " values.");
    }

    static void reportQueue(ArrayQueue queue) {
        System.out.println("The queue now holds " + queue.size() + " of " + CAPACITY + " values.");
    }
}