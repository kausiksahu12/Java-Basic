package Basics;

public class fanobj {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		fan f1 = new fan();
		fan f2 = new fan();
		
		f1.noofblades = 5;
		f1.brand = "SEC";
		f1.color = "Kala";
		f1.cost = 2220;
		System.out.println(f1.brand);
		System.out.println(f1.color);
		System.out.println(f1.cost);
		System.out.println(f1.noofblades);
		 
		f2.noofblades = 3;
		f2.brand = "Cromp";
		f2.color = "Dhala";
		f2.cost = 55265;
		System.out.println(f2.brand);
		System.out.println(f2.color);
		System.out.println(f2.cost);
		System.out.println(f2.noofblades);
		
		f1.roate();
		f1.giveAir();
		
		f2.roate();
		f2.giveAir();

	}

}
