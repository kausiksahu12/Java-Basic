package Basics;
class Car{
	String color;
	void drive() {
		System.out.println("Car is driving");
	}
}
public class ClassandObject {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car c = new Car();
		c.color = "Red";
		c.drive();
	}

}
