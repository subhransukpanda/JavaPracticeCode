package assignmentPractice;

public class PrintMultiFiveUsingForLoop {

	public static void main(String[] args) {
		for(int num = 1; num <= 100; num++) {
			if(num % 5 ==0) {
				System.out.println(num);
			}
		}

	}

}
