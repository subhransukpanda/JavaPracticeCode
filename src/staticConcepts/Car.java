package staticConcepts;

public class Car {
	
	String name;
	String engineNo;
	String chasisNo;
	static final int wheels = 4;

	public static void main(String[] args) {
		
	
		Car c1 = new Car();
		
		c1.name = " Audi x7";
		c1.engineNo = "AUCFGH98466";
		
		Car c2 = new Car();
		c2.name = " BMW BU9";
		c2.engineNo = "BMHDGHG8743686";
		
		Car c3 = new Car();
		c3.name = "TeslaT9";
		c3.engineNo = "TDHGVHGFD9476T";
		
		System.out.println(c3.name + " "+ c3.chasisNo + " "+c3.engineNo+ " "+ Car.wheels);
	
		
		
		
		

	}

}
