package assignmentPractice;

public class PrintOddNumbers {

	public static void main(String[] args) {
//		
//		for(int num = 1; num <= 100; num++) {
//			if(num % 2 != 0) {
//				System.out.println(num);
//			}
//			
//		}
		System.out.println("----------------------");
//		int num = 1;
//		while(num <= 100) {
//			if(num % 2 != 0) {
//				System.out.println(num);
//			}
//			num++;
//		}
		System.out.println("=================");
		
		int num = 1;
		do {
			if(num % 2 != 0) {
				System.out.println(num);
			}
			num++;
		} 
		while (num <= 100);
	}

}
