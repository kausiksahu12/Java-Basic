package Basics;
import java.util.Scanner;
public class Conditionalifelse {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the mark in the board: ");
		double a = sc.nextDouble();
		double b  = a/10;
		if(b>=5) {
			int i;
			for(i=1;i<=5;i++) {
			System.out.print(" *");
		}		
	} else if(b == 4) {
		for(int k = 0 ; k<b;k++) {
			System.out.println(" * ");
		}	
	} else if (b == 3) {
		for(int g = 0 ; g<b;g++) {
			System.out.println(" * ");
		}	
	} else if (b == 2) {
		for(int w = 0 ; w<b;w++) {
			System.out.println(" * ");
		}	
	}
	else if (b == 1) {
		for(int q = 0 ; q<b;q++) {
			System.out.println(" * ");
		}	
	}
	else {
		System.out.println("he fails");
	}
}
}
