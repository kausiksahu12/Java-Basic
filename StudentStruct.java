package Basics;
import java.util.Scanner;
class Student{
	String name;
	int age;
	int rollnumber;
	void inputdata() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Name: ");
		name = sc.nextLine();
		System.out.println("Enter the Age of the Student: ");
		age = sc.nextInt();
		System.out.println("Enter the Roll No of the Student:  ");
		rollnumber = sc.nextInt();
	}
	void display() {
		System.out.println("Student Details:");
		System.out.println("----------------");
		System.out.println("Name: " + name);
		System.out.println("Age: " + age);
		System.out.println("Roll Number: " + rollnumber);
	}
}
public class StudentStruct {
	public static void main(String[] args) {
		Student s1 = new Student();
		s1.inputdata();
		s1.display();
	}
}
