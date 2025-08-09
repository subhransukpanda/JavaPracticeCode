package superkeywordconcepts;

public class Bmw extends Car {

	int min_speed = 200;

	public Bmw() {
		super();
		System.out.println("BMW ...default constructor");
		

	}
	public Bmw(int i) {
		
		System.out.println("BMW ..parameterized constructor " + i);
		
	}

	public void displaySpeed() {
		System.out.println(min_speed);
		System.out.println(super.min_speed);
	}

	public void speed() {
		System.out.println("BMW.....speed");
		super.speed();
	}

}
