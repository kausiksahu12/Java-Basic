package Basics;
import java.util.Scanner;

public class Fibonaci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number:");
		int n = sc.nextInt();
		//System.out.println("Enter the number:");
		printfibo(n);
		
	}
	public static void printfibo (int m) {
		int a = 0 ;
		int b = 1;
		System.out.println("The fibonaci series is upto : " + m +"fibonaci");
		
		int i ;
		for(i=0;i<m;i++) {
			System.out.println(a + "");
			int n1 = a+b;
			a = b;
			b = n1;
		}
	}
	

}
