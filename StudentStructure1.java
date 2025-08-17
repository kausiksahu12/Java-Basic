package Basics;
import java.util.Scanner;
class Student12{
	String name;
	int roll;
	float mark;
	public void Student(String name, int roll, float marks) {
		this.name = name;
		this.roll = roll;
		this.mark = marks;
	}
	public void display() {
		System.out.println("Name: " + name +",Roll: " + roll + ", Marks: " + mark);
	}
}

public class StudentStructure1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number of students: ");
		int n = sc.nextInt();
		sc.nextLine();
		Student[] students = new Student[n];
		for(int i = 0; i<n;i++) {
			System.out.println("Enter details of student " + (i + 1) + ":");

            System.out.print("Name: ");
            String name = sc.nextLine();

            System.out.print("Roll: ");
            int roll = sc.nextInt();

            System.out.print("Marks: ");
            float marks = sc.nextFloat();
            sc.nextLine(); // Consume newline

            students[i] = new Student();  // Store in array
        }

        // Display student data
        System.out.println("\nStudent Details:");
        for (Student s : students) {
            s.display();
		}
	}
}
