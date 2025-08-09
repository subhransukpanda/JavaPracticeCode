package assignmentPractice;

public class Calculator {

	public void sum(int a, int b) {

		System.out.println("sum of two numbers..." + a + " and " + b);
		int sum = a + b;
		System.out.println(sum);
	}

	public void sub(int a, int b) {
		System.out.println("Substraction of two numbers.." + a + " and " + b);
		int sub = a - b;
		System.out.println(sub);
	}

	public void mul(int a, int b) {
		System.out.println("Multiplication of two numbers.." + a + " and " + b);
		int mul = a * b;
		System.out.println(mul);
	}

	public void div(int a, int b) {
		System.out.println("Division of two numbers.." + a + " and " + b);
		int div = a / b;
		System.out.println(div);
	}

	public void product(double a, double b) {     //product of two double numbers
		System.out.println("Product of two double type numbers.." + a + " and " + b);
		double result = a * b;
		System.out.println(result);

	}

	public static void main(String[] args) {

		Calculator c = new Calculator();
		c.sum(50, 25);
		c.sub(50, 25);
		c.mul(50, 25);
		c.div(50, 25);
		
		System.out.println("-------------");

		// Product of two double numbers
		
		c.product(10.0, 5.0);

	}

}
