package OOP_Encapsulation;

public class RegTest {

	public static void main(String[] args) {

		// POST-create user
		Register reg = new Register("Tom", 40, 9898989898L, "pune", true);

		// GET-show user profile
		System.out.println(reg.getName());
		System.out.println(reg.getAge());
		System.out.println(reg.getPhoneNumber());
		System.out.println(reg.getCity());
		System.out.println(reg.isPerm());

		System.out.println("---------------");

		// PUT- Update profile
		reg.setCity("banglore");
		reg.setPhoneNumber(9999999999l);

		// GET
		System.out.println(reg.getName());
		System.out.println(reg.getAge());
		System.out.println(reg.getPhoneNumber());
		System.out.println(reg.getCity());
		System.out.println(reg.isPerm());

		System.out.println("----------------");

		Register reg1 = new Register("Ravi", 123456789l);

		System.out.println(reg1.getName());
		System.out.println(reg1.getAge());
		System.out.println(reg1.getPhoneNumber());
		System.out.println(reg1.getCity());
		System.out.println(reg1.isPerm());

		System.out.println("=============");

		reg1.setCity("Delhi");
		reg1.setPerm(true);
		reg1.setAge(30);

		System.out.println(reg1.getName());
		System.out.println(reg1.getAge());
		System.out.println(reg1.getPhoneNumber());
		System.out.println(reg1.getCity());
		System.out.println(reg1.isPerm());

	}

}
