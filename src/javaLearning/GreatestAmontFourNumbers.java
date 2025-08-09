package javaLearning;

public class GreatestAmontFourNumbers {

	public static void main(String[] args) {
		 
		int p = 25, q = 78, r = 87, s = 97;
		
		if(p>q && p>r && p>s) {
			System.out.println(p+" is the greatest :");
		}
		else if (q>r && q>s) {
			
			System.out.println(q+" is the greatest :");
		}
		else if (r>s) {
			System.out.println(r+" is the greatest :");
		}
		else {
			System.out.println(s+" is the greatest :");
		}
		
		System.out.println("---------------------------");
		
		int m = 25;
		if (m>0) {
			System.out.println(m+" is positive");
		}
		else {
			System.out.println(m+" is negative");
		}
		
		int n = 23;
		if(n%2==0) {
			System.out.println(n+" is even");
		}
		else {
			System.out.println(n+" is odd");
		}
		
		
	}

}
