package superkeywordconcepts;

public class Car extends Vehicle {

	int min_speed = 100;

	public Car() {

		this(23);
		System.out.println("Car......default constructor");
	}

	public Car(int i) {

		System.out.println("Car......parameterized constructor" + i);
	}

	public void speed() {
		System.out.println("car.....speed");
	}

}
