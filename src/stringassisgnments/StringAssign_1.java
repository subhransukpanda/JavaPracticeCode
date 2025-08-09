package stringassisgnments;

public class StringAssign_1 {

	public void checkEquality(String s1, String s2) {
		if (s1 == null) {
			System.out.println("first string can not be null");
		} else if (s1.equals(s2)) {
			System.out.println("Both strings are equal");
		} else {
			System.out.println("Both strings are not equal");
		}

	}

	public static void main(String[] args) {
		StringAssign_1 obj = new StringAssign_1();
		obj.checkEquality("java", "JAVA");

	}

}
