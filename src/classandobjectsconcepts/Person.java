package classandobjectsconcepts;

public class Person {

	// Merhod Overloading
	// Within the same class if multiple methods availabel-
	// 1. with same name
	// 2. with different Params
	// 3. different types of params
	// 4. different sequesnce / orders of params
	// 5. return type does not matter

	public void test() {

	}

	public void test(int a) {

	}

	public void test(String a) {

	}

	public void test(int a, int b) {

	}

	public void test(String a, int b) {

	}

	public void test(int a, String b) {

	}

	public void test(int a, String b, int c) {

	}

	// real time use cases
	// amazon-Search Overloading
	public void search() {

	}

	public void search(String name) {

	}

	public void search(String name, int price) {
		System.out.println(name + " " + price);
	}

	public void search(String name, int price, String color) {

	}

	// Login Overloading

	public void login(String userName, String password) {

	}

	public void login(String userName, String password, String role) {

	}

	public void login(String userName, String password, int otp) {

	}

	// Payment Overloading

	public void doPayment(String cc, int cvv) {

	}

	public void doPayment(String upi) {

	}

	public void doPayment(String cc, int cvv, int otp) {

	}
	
	//Booking Overloading

	public void book(String stPoint , String endPoint) {
		
	}
	public void book(String stPoint , String endPoint, String carType) {
		
	}
	public void book(String stPoint , String endPoint, int noOfPersons) {
		
	}
	
	
	
	public void pop(float a) {
		System.out.println("Hi");
	}

	public void pop(double a) {
		System.out.println("Bye");
	}

	public static void main(String[] args) {

		Person p = new Person();
		p.search("mouse");
		p.search("laptop", 100);
		p.pop(34.45);

	}

}
