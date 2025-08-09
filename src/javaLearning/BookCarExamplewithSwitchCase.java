package javaLearning;

public class BookCarExamplewithSwitchCase {

	public static void main(String[] args) {
		
		String carType = "Premium";
		
		switch (carType) {
		
		case "mini":
			System.out.println("book mini car");
			break;
		case "sedan":
			System.out.println("book sedan car");
			break;
		case "suv":
			System.out.println("book suv car");
			break;
		case "premium":
			System.out.println("book premium car");
			break;

		default:
			System.out.println("select the right car type: "+carType);
			break;
		}

	}

}
