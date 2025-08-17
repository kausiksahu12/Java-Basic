package Basics;

public class Memberinner {
	int a = 20;
	class Inner {
		void show() {
			System.out.println("Member Inner class: " + a);
		}
	}
	public static void main(String[] args) {
		Memberinner m = new Memberinner();
		Memberinner.Inner inner = m.new Inner();
		inner.show();
		
		
	}

}
