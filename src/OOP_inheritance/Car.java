package OOP_inheritance;

public  class Car extends Vehicle {
	
	//final:
	//1. to provide constant values
	//2. to prevent method overriding
	//3. to prevent inheritance

	public void start() {
		System.out.println("car.....starts");

	}

	public void stop() {
		System.out.println("car.....stop");

	}

	public void refuel() {
		System.out.println("car.....refuel");

	}

	@Override
	public void engine() {
		System.out.println("Car ------engine");
	}

	// can not be overridden but van be inherited
	public static void billing() {
		System.out.println("Car----billing");
	}

	// can not be overridden can not be inherited
	private void testing() {
		System.out.println("car----testing");
	}

	//final method can not be overridden but can be inherited
	public final void power() {

		System.out.println("car---power");
	}
	
	public final static void abs() {
		
		System.out.println("car----ABS");
	}

}
