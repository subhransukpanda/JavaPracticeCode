package javaLearning;

import java.util.Arrays;

public class ArrayConcepts {

	public static void main(String[] args) {
		int k[] = new int[4];
		k[0] = 10;
		k[1] = 20;
		k[2] = 30;
		k[3] = 40;

		System.out.println(k[0]);
		System.out.println(k[1]);
		System.out.println(k[2]);
		System.out.println(k[3]);
		System.out.println("--------------");

		for (int i = 0; i < k.length; i++) {
			System.out.println(k[i]);
		}
		System.out.println(k);
		System.out.println(Arrays.toString(k));
		
		int ar[] = {23,50,45,60};
		System.out.println(ar[0]);
		System.out.println(ar[1]);
		System.out.println(Arrays.toString(ar));
		
	}

}
