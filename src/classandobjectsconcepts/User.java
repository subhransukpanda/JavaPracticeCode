package classandobjectsconcepts;

public class User {

	String name;
	int age;
	String city;

	public static void main(String[] args) {

		User u1 = new User();

		u1.name = "ravi";
		u1.age = 34;
		u1.city = "pune";

		User u2 = new User();

		u2.name = "peter";
		u2.age = 40;
		u2.city = "banglore";

		User u3 = new User();

		u3.name = "asim";
		u3.age = 29;
		u3.city = "delhi";

		User u4 = new User();

		u4.name = "nidhi";
		u4.age = 42;
		u4.city = "mumbai";
		
		System.out.println(u1.name + " "+u1.age+ " "+u1.city);
		System.out.println(u2.name + " "+u2.age+ " "+u2.city);
		System.out.println(u3.name + " "+u3.age+ " "+u3.city);
		System.out.println(u4.name + " "+u4.age+ " "+u4.city);
		
		System.out.println("------------");
		
		u1 = u2;
		System.out.println(u1.name + " "+u1.age+ " "+u1.city);//peter
		System.out.println(u2.name + " "+u2.age+ " "+u2.city);//peter
		System.out.println(u3.name + " "+u3.age+ " "+u3.city);//asim
		System.out.println(u4.name + " "+u4.age+ " "+u4.city);//nidhi
		
		System.out.println("===========");
		
		u2 = u3;
		System.out.println(u1.name + " "+u1.age+ " "+u1.city);//peter
		System.out.println(u2.name + " "+u2.age+ " "+u2.city);//asim
		System.out.println(u3.name + " "+u3.age+ " "+u3.city);//asim
		System.out.println(u4.name + " "+u4.age+ " "+u4.city);//nidhi
		
		System.out.println("******************");
		
		u3 = u4;
		System.out.println(u1.name + " "+u1.age+ " "+u1.city);//peter
		System.out.println(u2.name + " "+u2.age+ " "+u2.city);//asim
		System.out.println(u3.name + " "+u3.age+ " "+u3.city);//nidhi
		System.out.println(u4.name + " "+u4.age+ " "+u4.city);//nidhi
		
		System.out.println("--------------------");
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
