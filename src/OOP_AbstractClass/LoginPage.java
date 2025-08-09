package OOP_AbstractClass;

public class LoginPage extends Page{
	
	public LoginPage() {
		
		System.out.println("Loginpage -----default constr");
	}
	public LoginPage(int i) {
		System.out.println("Loginpage -----parameterized constr"+ i);
	}
	
	

	@Override
	public void title() {
		System.out.println("LP----Title");
		
	}

	@Override
	public void url() {
		System.out.println("LP----URL");
		
	}
	
	@Override
	public void defaultPageTimeOut() {
		System.out.println("page----time out = 5 sec");
	}
	
	
	public void doLogin() {
		System.out.println("Lp----login to App");
	}
	
	
	
	
	
	
	
	

}
