package methodassignments;

public class OddEven {

	public boolean oddEvenCheck(int a) {
		if (a % 2 == 0) {
			System.out.println("Even");
			return true;
		} else {
			System.out.println("Odd");
			return false;
		}
	}

	public static void main(String[] args) {
		
		OddEven obj = new OddEven();
		Boolean r = obj.oddEvenCheck(33);
		System.out.println(r);
		

	}

}
