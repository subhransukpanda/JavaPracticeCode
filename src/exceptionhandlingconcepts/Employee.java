package exceptionhandlingconcepts;

public class Employee {

	String name;

	public static void main(String[] args) {

		System.out.println('A');
		System.out.println('A');
		System.out.println('A');

		try {

			Employee e1 = new Employee();
			//e1 = null;
			System.out.println(e1.name);
			int i = 9 / 0;

		} catch (NullPointerException e) {
			System.out.println("NPE is coming...");
			e.printStackTrace();
		} catch (ArithmeticException e) {
			System.out.println("AE is coming...");
			e.printStackTrace();
		}

		System.out.println("bye");

	}

}
