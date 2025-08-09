package javaLearning;

import java.util.Arrays;

public class LoopsPractice {

	public static void main(String[] args) {

		int i = 1;
		while (i <= 100) {
			if (i == 5) {
				System.out.println("hi");
				break;
			}
			System.out.println(i);
			i++;
		}

		int runs = 0;
		while (runs <= 100) {
			System.out.println(runs);
			if (runs == 25) {
				System.out.println("25 runs");
			}

			if (runs == 50) {
				System.out.println("half century");
			}

			if (runs == 100) {
				System.out.println("century");
			}

			runs++;
		}
		System.out.println("--------------");

		// 1 3 5 7 9

		for (int k = 1; k <= 10; k++) {
			System.out.println(k);

		}

		// Remove one element from an Array
		int p[] = { 22, 34, 88, 26, 39, 31, 90, 24 };
		int q[] = new int[p.length - 1];
		int j = 0;
		for (int m = 0; m < p.length; m++) { 
			if (p[m] != 24) {
				q[j] = p[m];
				j++;
			}
		}
		System.out.println(Arrays.toString(p));
		System.out.println(Arrays.toString(q));
		
		Object player1[]= {"sachin",42,"MI","19-02-1976",'M',116.8};
	    Object player2[]= {"Dhoni",38,"CSK","23-06-1982",'M',150.66};
	    Object player3[]= {"Virat",36,"RCB","14-08-1984",'M',129.0};
	    
	    System.out.println(Arrays.toString(player1));
	    System.out.println(Arrays.toString(player2));
	    System.out.println(Arrays.toString(player3));
	    
	 
	  
	    

	}

}
