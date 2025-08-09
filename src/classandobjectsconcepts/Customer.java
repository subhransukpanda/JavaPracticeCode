package classandobjectsconcepts;

public class Customer {
		
	String name;
	int age;
	
	//no return no ip
	public void test() {
		System.out.println("Test Method");
		int i = 10;
		System.out.println(i);
	}
	
	//some return no ip
	public int sum() {
		System.out.println("Sum method");
		int a = 10;
		int b = 30;
		int z = a+b;
		return z;
	}
	
	//return String
	public String getTrainerName() {
		System.out.println("getting trainer name");
		String name = "subhransu";
		return name;
	}
	
	public short getNumber() {
		System.out.println("getting number");
		return 100;
	}
	
	//some return and some IP
	public int add(int a, int b) {
		System.out.println("adding two numbers");
		int sum = a+b;
		return sum;
	}


	public static void main(String[] args) {
		
		Customer c1 = new Customer();
		c1.test();
		
		int resultSum = c1.sum();
		System.out.println(resultSum);
		
		String trName = c1.getTrainerName();
		System.out.println(trName);
		if(trName.equals("subhransu")) {
			System.out.println("PASS");
		}
		else {
			System.out.println("FAIL");
		}
		
		short s1 = c1.getNumber();
		System.out.println(s1);
		int resultOfAddition = c1.add(50, 60);
		System.out.println(resultOfAddition);
				
	
	}

}
