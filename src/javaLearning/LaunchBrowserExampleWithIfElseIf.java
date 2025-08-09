package javaLearning;

public class LaunchBrowserExampleWithIfElseIf {

	public static void main(String[] args) {
		
		String browser = "IE";
		
		if(browser.equals("chrome")) {
			System.out.println("launch Chrome");
		}
		else if(browser.equals("firefox")) {
			System.out.println("launch Firefox");
		}
		else if(browser.equals("IE")) {
			System.out.println("launch IE");
		}
		else if(browser.equals("safari")) {
			System.out.println("launch Safari");
		}
		else {
			System.out.println("please pass the right browser");
		}
			
		

	}

}
