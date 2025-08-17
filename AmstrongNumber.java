package Basics;
import java.util.Scanner;
public class AmstrongNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number: ");
		int num = sc.nextInt();
		
		int originalNumber = num;
		int sum = 0;
		
		int digits = String.valueOf(num).length();
		
		while (num > 0) {
			int digit = num % 10;
			sum += Math.pow(digit, digits);
			num /= 10;
		}
		
		if (sum == originalNumber) {
			System.out.println(originalNumber + "is an Armstrong Number.");
		} else  {
			System.out.println(originalNumber + " is not an Armostrong number.");
		}
		sc.close();
		
	}

}
