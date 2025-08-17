package Basics;

public class Arithmeticexceptionexample {
	public static void main(String[] args) {
		try {
			int a = 10, b=0;
			int c = a/b;
		} catch (ArithmeticException e) {
			System.out.print("cannot divide by zero!");
		} finally {
			System.out.print("Always executed (finally blocked)");
		}
	}
}
