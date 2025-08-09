package OOP_AbstractClass;

public abstract class Page {
	
	//can create the object of abstract class
	
	// no abstract methods-----0% abstraction
	//all abstract ---100% abstarction
	//partial abstarction-0 to 100% abstarction
	
	public Page() {
		this(30);
		System.out.println("Page----default constr");
	
	}
	public Page(int i) {
		System.out.println("Page----parameterized constr"+ i);
	}
	
	
	
	public abstract void title();
	public abstract void url();
	
	public void defaultPageTimeOut() {
		System.out.println("page----time out = 20 sec");
	}
	
	public static void displayFooters() {
		System.out.println("page----display footers");
	}
	
	public final void displayLogo() {
		System.out.println("page-----logo");
	}
	
	
	
	

}
