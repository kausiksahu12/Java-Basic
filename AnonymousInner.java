package Basics;
abstract class Aanimal{
	abstract void sound();
}
public class AnonymousInner {
	public static void main(String[] args) {
		Aanimal dog = new Aanimal() {
			void sound() {
				System.out.print("Anonymous INner class: Bark");
			}
		};
		dog.sound();
	}
}
