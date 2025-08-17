package Basics;
import java.util.Scanner;
public class Stackinjavat{
	int top = -1;
	int maxsize;
	int[] stack;
	
	public void Stackinjava(int size) {
		maxsize = size;
		stack = new int[maxsize];
	}
	void push(int value) {
		if (top == maxsize -1) {
			System.out.println("Stack overflow");
		} else {
			stack[++top] = value;
			System.out.println("Pushed: " + value);
		}
	}
	void pop() {
		if (top == -1) {
			System.out.println("Stack Underflow");
		} else {
			System.out.println("Popped: " +stack[top--]);
		}
	}
	void peek() {
		if(top == -1) {
			System.out.println("Stack is empty");
		} else {
			System.out.println("Top element: " + stack[top]);
		}
	}
	void display() {
		if (top == -1) {
			System.out.println("Stack is empty!");
		} else {
			System.out.println("Stack Elements: ");
			for(int i = 0;i<= top ; i++) {
				System.out.print(stack[i] + " ");
			}
			System.out.print(false);
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter size of stack: ");
		int size1 = sc.nextInt();
		Stackinjavat stack = new Stackinjavat();
		int choice;
		do {
            System.out.println("\n--- Stack Menu ---");
            System.out.println("1. Push");
            System.out.println("2. Pop");
            System.out.println("3. Peek");
            System.out.println("4. Display");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter value to push: ");
                    int val = sc.nextInt();
                    stack.push(val);
                    break;
                case 2:
                    stack.pop();
                    break;
                case 3:
                    stack.peek();
                    break;
                case 4:
                    stack.display();
                    break;
                case 5:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}
		
