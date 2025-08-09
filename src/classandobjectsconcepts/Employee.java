package classandobjectsconcepts;

public class Employee {

	String name;
	int age;
	double salary;
	String city;

	public static void main(String[] args) {

		Employee obj = new Employee();
		System.out.println(obj);

		obj.name = "alok";
		obj.age = 42;
		obj.salary = 1000;
		obj.city = "pune";

		System.out.println(obj.name + " " + obj.age + " " + obj.salary + " " + obj.city);

		Employee obj1 = new Employee();
		System.out.println(obj1.name + " " + obj1.age + " " + obj1.salary + " " + obj1.city);
		obj1 = obj;
		System.out.println(obj1.name + " " + obj1.age + " " + obj1.salary + " " + obj1.city);

		// no refernece object

		new Employee();
		new Employee().name = "rajiv";

		// just reference name

		Employee obj2;
		obj2 = new Employee();
		obj2.name = "ravi";
		System.out.println(obj2.name);

		// null reference Object

		//Employee obj3 = new Employee();
		//obj3 = null;

		// obj3.name = "peter"; //Null pointer exception
		//System.out.println(obj3.name);

	}

}
