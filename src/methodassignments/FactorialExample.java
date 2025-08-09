package methodassignments;

public class FactorialExample {

	public int factorial(int a) {
		int result = 1;

		if (a == 0) {
			return 0;
		} else {
			for (int i = 1; i <= a; i++) {

				result = result * i;
			}
			return result;

		}

	}

	public static void main(String[] args) {

		FactorialExample obj = new FactorialExample();
		int result = obj.factorial(4);
		System.out.println(result);

	}

}
