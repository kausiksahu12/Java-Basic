package Basics;
import java.util.Scanner;
class Animal{
	public void sound(){
		System.out.println("The Animal are sounding:");
	}
}
class Dog extends Animal{
	public void sound() {
		System.out.println("Dog Barks");
	}
}
class Cat extends Animal{
	public void sound() {
	System.out.println("Cat is meow");
	}
}
public class Polymorphismexample {
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter animal type (dog/cat): ");
        String input = scanner.nextLine().toLowerCase();
        Animal animal;
        if (input.equals("dog")) {
            animal = new Dog(); 
        } else if (input.equals("cat")) {
            animal = new Cat(); 
        } else {
            animal = new Animal();
        }
        animal.sound();  
        scanner.close();
    }
}
	


