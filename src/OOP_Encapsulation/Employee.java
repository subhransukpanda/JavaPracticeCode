package OOP_Encapsulation;

public class Employee {

	private String name;
	private int age;
	private double salary;
	private int amount;
	
	private void calculateShareAmount(int fee) {
		int i = 10;
		//int fee = 20;
		amount = i+fee;
	}
	
	public int getAmount(int fee) {
		calculateShareAmount(fee);
		return amount;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}

	

}
