package methodassignments;

public class MaxMinAmongThreeNumbers {

	public void maximum(int a, int b, int c) {

		if (a > b && a > c) {

			System.out.println("Maximum is : "+a);
		} else if (b > c) {
			System.out.println("Maximum is : "+b);
		} else {
			System.out.println("Maximum is : "+c);
		}

	}

	public void minimum(int a, int b, int c) {
		if (a < b && a < c) {

			System.out.println("Minimum is : "+a);
		} else if (b < c) {
			System.out.println("Minimum is : "+b);
		} else {
			System.out.println("Minimum is : "+c);
		}
	}

	public static void main(String[] args) {

		MaxMinAmongThreeNumbers obj = new MaxMinAmongThreeNumbers();
		 obj.maximum(7000, 10000, 400);
		obj.minimum(7000, 10000, 400);
		

	}

}
