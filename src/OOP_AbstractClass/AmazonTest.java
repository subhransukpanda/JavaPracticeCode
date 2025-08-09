package OOP_AbstractClass;

public class AmazonTest {

	public static void main(String[] args) {
		
		LoginPage lp = new LoginPage();
		
		lp.title();
		lp.url();
		lp.defaultPageTimeOut();
		lp.displayLogo();
		Page.displayFooters();
		lp.doLogin();
		
		System.out.println("--------");
		
		//Top Casting
		
		Page p = new LoginPage();
		p.title();
		p.url();
		p.defaultPageTimeOut();
		
		
		//downcasting at compile time not allowed
		
		
		
		
		
		
		
	}

}
