package Basics;
import java.util.Scanner;
public class polymoriphismjava {
		 public static double add(double c , double d) {
			return c+d;
		}
		public static double sub(double a , double b) {
			return a -b;
		}
		public static void main(String[] args) {
			//Calculator calc = new Calculator();
			Scanner sc = new Scanner(System.in);
			System.out.print("Enter first number: ");
	        double num1 = sc.nextDouble();

	        System.out.print("Enter second number: ");
	        double num2 = sc.nextDouble();

	        double result = add(num1, num2);  // Calls double version
	        System.out.println("Result: " + result);
	        double result1 = sub(num1, num2);  // Calls double version
	        System.out.println("Result: " + result1);
	        
	        /*
	        System.out.print("Enter first number: ");
	        double num3 = sc.nextDouble();

	        System.out.print("Enter second number: ");
	        double num4 = sc.nextDouble();

	        double result1 = sub(num3, num4);  // Calls double version
	        System.out.println("Result: " + result1);

	        sc.close();*/
	}
}
