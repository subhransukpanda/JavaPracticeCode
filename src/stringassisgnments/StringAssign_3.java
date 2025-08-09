package stringassisgnments;

public class StringAssign_3 {

	public void printLastAndFirstCharacter(String s) {

		System.out.println(s.charAt(0));
		System.out.println(s.charAt(s.length() - 1));
	}

	public static void main(String[] args) {

		StringAssign_3 obj = new StringAssign_3();
		obj.printLastAndFirstCharacter("JAVA");

	}

}
