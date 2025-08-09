package assignmentPractice;

public class LoopExampleone {

	public static void main(String[] args) {
		
		//while loop
		int num = 1;
		while (num <= 5) {
			System.out.println("I am Batman");
			num++;
		}

		System.out.println("----------------------");
		
		//do while loop

		int count = 1;
		do {
			System.out.println("I am Batman");
			count++;
		} 
		while (count <= 5);
		
		System.out.println("======================");
		
		//for loop
		
		for(int pointer = 1; pointer <=5; pointer++) {
			
			System.out.println("I am Batman");
		}

	}

}
