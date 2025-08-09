package OOP_inheritance;

public class BMW extends Car {

	// Method overriding

	@Override
	public void start() {
		System.out.println("BMW.....starts");

	}

	public void autoParking() {
		System.out.println("BMW.....auto parking");

	}
	
	@Override
	public void engine() {
		System.out.println("BMW  ------Turbo engine");
	}
	
	
	//Method Hiding       --when you trying to have same parent class static method in child class
	
	public static void billing() {
		System.out.println("BMW----billing");
	}
	
	
	
	

}
