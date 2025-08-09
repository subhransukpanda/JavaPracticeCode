package staticConcepts;

public class MainMethodConcepts {

	public static void main(String[] a) {
		
		System.out.println("This is main guy");
		
		MainMethodConcepts.main(5);
		MainMethodConcepts.main(10, "subhransu");

	}
	public static void main(int a) {
		
		System.out.print("Hi");
		System.out.println(a);
		
		
	}
	public static void main(int a, String b) {
		System.out.print("Hello");
		System.out.println(a+b);
		
	}

}
