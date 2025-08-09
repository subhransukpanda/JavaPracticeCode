package assignmentPractice;

public class PrintFloatingNumbersUsingLoops {

	public static void main(String[] args) {
		
		double d = 1.0;
		while(d <= 10.0) {
			System.out.println(d);
			d++;
		}
		System.out.println("--------------");
		for(double d1 = 1.0; d1 <= 10.0; d1++) {
			System.out.println(d1);
		}
		System.out.println("==========");
		//Print 0 9 18 27 36 .....99
		for(int numbers = 0; numbers <= 100; numbers++ ) {
			if(numbers % 9 ==0) {
				System.out.println(numbers);
			}
		}

	}

}
