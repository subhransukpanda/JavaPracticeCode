package staticConcepts;

public class Employee {

	String name;
	static int age;

	public void getEmail() {

		System.out.println("getEmail method");

	}

	public static void sendEmail() {

		System.out.println("sendEmail method");

	}

	public static void main(String[] args) {

		Employee e = new Employee();
		e.name = "tom";
		Employee.age = 30;
		System.out.println(e.name + " " + Employee.age);
		
		e.getEmail();
		Employee.sendEmail();
		

	}

}
