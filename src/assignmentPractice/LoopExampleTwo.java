package assignmentPractice;

public class LoopExampleTwo {

	public static void main(String[] args) {

		// Do while loop
		int counter = 1;
		do {
			System.out.println("I am Batman " + counter);
			counter++;
		} while (counter <= 9);

		System.out.println("-------------------");
		// while loop

		int num = 1;
		while (num <= 9) {
			System.out.println("I am Batman " + num);
			num++;
		}
		System.out.println("-------------");
		//for loop
		for(int pointer = 1; pointer <= 9; pointer++) {
			System.out.println("I am Batman "+pointer);
		}

	}

}
