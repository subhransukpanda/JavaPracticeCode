package methodcallingconcepts;

public class User {
	
	public void sendEmail() {
		System.out.println("Sending Email");
	}
	public static void getEmail(User u) {
		System.out.println("Getting Email");
		u.sendEmail();
		User.readEmail(u);
		u.test(10);
	}
	
	public static void readEmail(User u) {
		System.out.println("Reading Email");
		u.sendEmail();
	}
	
	public void test(int a) {
		System.out.println(a);
	}
	public static void main(String[] args) {
		
		User u1 = new User();
		User.getEmail(u1);   //call by reference
		
		u1.test(50); //call by value

	}

}
