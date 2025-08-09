package assignmentPractice;

public class Circle {

	public void circumference(double a) {
		System.out.println("calculating circumference of a circle..");
		double cir = 2 * Math.PI * a;
		System.out.println(cir);
	}
	
	public void area(double a) {
		System.out.println("calculating area of a circle..");
		double area = Math.PI * a * a;
		System.out.println(area);
	}

	public static void main(String[] args) {
		
		Circle cir = new Circle();
		cir.circumference(12.3);
		cir.area(12.3);

	}

}
