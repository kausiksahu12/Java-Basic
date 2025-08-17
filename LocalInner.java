package Basics;

public class LocalInner {
	void display() {
		int num = 30;
		class localinner {
			void print() {
				System.out.println("Local Inner Class: " + num);
			}
		}
		localinner obj = new localinner();
		obj.print();
	}
	public static void main(String[] args) {
		new LocalInner().display();
	}

}
