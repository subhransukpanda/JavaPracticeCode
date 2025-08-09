package assignmentPractice;

public class ExampleUsingBreakInLoop {

	public static void main(String[] args) {
		for (int i = 1; i <= 10; i++) {
			System.out.println(i);
				if (i % 7 == 0) {
					System.out.println("bye, see you tomorrow");
					break;
			}
		}

	}

}
