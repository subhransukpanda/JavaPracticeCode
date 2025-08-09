package constructorchaining;

public class Employee {

	String name;
	int age;
	double salary;

	public Employee() {
		this("ravi", 30);

	}

	public Employee(String name, int age) {
		this(name, age, 500.0);
		this.name = "peter";
		this.age = 40;

	}

	public Employee(String name, int age, double salary) {

		this.name = name;
		this.age = age;
		this.salary = salary;
	}

	public static void main(String[] args) {

		Employee obj = new Employee();

		System.out.println(obj.name);
		System.out.println(obj.age);
		System.out.println(obj.salary);

	}

}
