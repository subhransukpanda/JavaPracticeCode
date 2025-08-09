package constructorconcepts;

public class User {

	String name;
	int age;
	String city;
	double salary;
	char gender;
	boolean isActive;

	public User(String name, int age, char gender) {

		this.name = name;
		this.age = age;
		this.gender = gender;
	}

	public User(String name, String city) {

		this.name = name;
		this.city = city;
	}

	public User(String name, int age, String city, double salary, char gender, boolean isActive) {

		this.name = name;
		this.age = age;
		this.city = city;
		this.salary = salary;
		this.gender = gender;
		this.isActive = isActive;
	}

	public static void main(String[] args) {

		User u1 = new User("ravi", 26, 'm');
		System.out.println(u1.name + " " + u1.age + " " + u1.gender);

		User u2 = new User("peter", "pune");
		System.out.println(u2.name + " " + u2.city);
		
		User u3 = new User("jitu", 34, "delhi", 15000.00, 'M', true);
		System.out.println(u3.name + " "+ u3.age + " "+ u3.city+ " "+ u3.salary+ " "+ u3.gender+ " "+ u3.isActive );

	}

}
