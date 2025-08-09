package methodassignments;

public class Person {

	public boolean vote(int age) {
		if (age >= 18) {
			System.out.println("he/she is eligible to vote");
			return true;
		} else {
			System.out.println("he/she is not eligible to vote");
			return false;
		}
	}

	public static void main(String[] args) {
		
		Person sudheer = new Person();
		boolean isEligible = sudheer.vote(15);
		System.out.println(isEligible);

	}

}
