package Basics;

public class Multiplecatchblockexample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int[] arr = new int[3];
			arr[5] = 10;
		} catch (ArithmeticException e) {
			System.out.print("Arithmetic error");
		}catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Array index out of bounds");
		} catch (Exception e) {
			System.out.println("General exception");
		}

	}

}
