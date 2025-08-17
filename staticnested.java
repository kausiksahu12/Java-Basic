package Basics;

public class staticnested {
	static int outervalue = 10;
	static class StaticNested {
		void display() {
			System.out.println("Static nested class: "+ outervalue);
		}
	}
	public static void main(String[] args) {
		staticnested.StaticNested obj = new staticnested.StaticNested();
		obj.display();
		
	}

}
