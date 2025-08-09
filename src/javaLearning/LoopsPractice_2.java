package javaLearning;

public class LoopsPractice_2 {

	public static void main(String[] args) {

		// 2 4 6 8 10
		int i = 1;
		do {
			i++;
			System.out.println(i);
			i++;
		} while (i <= 10);

		System.out.println("-------------");

		// 12345hi
		int j = 1;
		do {
			System.out.println(j);
			if (j == 5) {
				System.out.println("hi");
				break;
			}
			j++;

		} 
		while (j <= 100);
		
		System.out.println("=======");
		//print even number between 1 to 100 using %
		for(char alpha='a'; alpha <= 'z'; alpha++) {
			System.out.println(alpha);
				if(alpha=='y') {
					System.out.println("execute mu test cases");
					break;
				}
		}
		
		System.out.println("----------------");
		int count=0;
		while(true) {
			System.out.println("Checking the elememnt in attempt "+count);
				if(count==10) {
					System.out.println("element is displayed....click");
					break;
				}
			count++;	
		}
		
		
		
		
		
		
		
		
		
		
		
	}

}
