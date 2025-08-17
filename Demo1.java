package Basics;

import java.util.Scanner;

public class Demo1 {
	public static double add (double num1, double num2) {
		return num1+num2;
	}
	public static double sub (double num1 , double num2) {
		return num1-num2;
	}
	public static double multi(double num1 , double num2) {
		return num1*num2;
	}
	public static double div(double num1, double num2) {
		return num1/num2;
	}
	public static double modulous(double num1 , double num2) {
		return num1%num2;
	}
	public static void main(String[] args) {
		//Calculator calc = new Calculator();
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        double result = add(num1, num2);
        System.out.println("Result: " + result);
        double result1 = sub(num1, num2); 
        System.out.println("Result: " + result1);
        
        double result2 = multi(num1, num2);  
        System.out.println("Result: " + result2);
        
        double result3 = div(num1, num2);  
        System.out.println("Result: " + result3);
        
        double result4 = modulous(num1, num2); 
        System.out.println("Result: " + result4);
	}
}
