package OOP_Abstraction;

public interface USMedical extends WHO, UN {
	
	int min_fee = 10;
	//interface variable in static & final in nature

	// Method has no body:Abstract methods
	//Static abstract method is not allowed
	public void physioServices();

	public void cardioServices();

	public void ENTServices();
	
	public void emergencyServices();
	
	//JDK 1.8 
	
	//interface can have static method with method body
	public static void USPharmacy() {
		System.out.println("US-----Pharmacy");
	}
	
	//can have default method (non-static) with method body
	default void billing() {
		System.out.println("US---medical billing");
	}

}
