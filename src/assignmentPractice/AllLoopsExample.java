package assignmentPractice;

public class AllLoopsExample {

	public static void main(String[] args) {
		//for loop
		for(int counter = 1; counter <= 10; counter++) {
			System.out.println("Hello World");
		}
		
		System.out.println("-------------");
		//while loop
		int pointer = 1;
		while(pointer <= 10) {
			System.out.println("Hello World");
			pointer++;
		}
		System.out.println("==============");
		//do while loop
		int num = 1;
		do {
			System.out.println("Hello World");
			num++;
		} 
		while (num <= 10);

	}

}
