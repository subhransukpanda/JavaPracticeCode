package stringassisgnments;

public class StringAssign_2 {
	public String removeSpaces(String s1) {
		String s2 = "";
		for (int i = 0; i < s1.length(); i++) {
			if (s1.charAt(i) != ' ') {
				s2 = s2 + s1.charAt(i);
			}
		}
		return s2;
	}

	public static void main(String[] args) {

		StringAssign_2 obj = new StringAssign_2();
		String s =obj.removeSpaces("    Hello    Everyone    ");
		System.out.println(s);

	}

}
