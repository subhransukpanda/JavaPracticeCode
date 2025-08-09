package OOP_Encapsulation;

public class EmployeeTest {

	public static void main(String[] args) {
	
		
		Employee e1 = new Employee();
		
		e1.setName("subhransu");
		e1.setAge(35);
		e1.setSalary(5000.0);
		
		System.out.println(e1.getName());
		System.out.println(e1.getAge());
		System.out.println(e1.getSalary());
		
		Employee e2 = new Employee();
				
		System.out.println(e2.getName());
		System.out.println(e2.getAge());
		System.out.println(e2.getSalary());
		
		System.out.println("------------");
		
		Employee e3 = new Employee();
		
		System.out.println(e3.getAmount(100));
		System.out.println(e2.getAmount(5));
		
		System.out.println("------------");
		
		//LoginPage test
		
		LoginPage lp1 = new LoginPage();
		
		lp1.setUsername("admin@gmal.com");
		lp1.setPassword("admin@123");
		
		lp1.doLogin();
		
		LoginPage lp2 = new LoginPage();
		
		lp2.setUsername("cust@gmal.com");
		lp2.setPassword("cust@123");
		lp2.doLogin();
		
		
	}

}
