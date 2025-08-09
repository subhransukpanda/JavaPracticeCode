package classandobjectsconcepts;

public class Testing {
	
	public boolean launchBrowser(String browserName) {
		System.out.println("Launching Browser..."+browserName);
		boolean flag = true;
		switch (browserName.trim().toLowerCase()) {
		case "chrome":
			System.out.println("Launch Chrome...PASS");
			break;
		case "firefox":
			System.out.println("Launch firefox...PASS");
			break;
		case "safari":
			System.out.println("Launch safari...PASS");
			break;
		case "edge":
			System.out.println("Launch edge...PASS");
			break;

		default:
			System.out.println("please pass the right browser..."+browserName);
			flag = false;
			break;
		}
		
		return flag;
	}
	
	//Using if else
	public boolean launchBrowserTest(String browserName) {
		System.out.println("Launching Browser..."+browserName);
		boolean flag = true;
		browserName = browserName.trim().toLowerCase();
			if(browserName.equals("chrome")) {
				System.out.println("launch chrome...");
			}
			else if(browserName.equals("forefox")) {
				System.out.println("launch firefox");
			}
			else if(browserName.equals("safari")) {
				System.out.println("launch safari...");
			}
			else if(browserName.equals("edge")) {
				System.out.println("launch edge...");
			}
			else {
				System.out.println("pass the right browser..."+browserName);
				flag = false;
			}
		return flag;
	}
	
	public static void main(String[] args) {
		
		Testing test = new Testing();
		if(test.launchBrowser("safari")) {
			System.out.println("enter the url");
		}
		System.out.println("---------");
		
		boolean f= test.launchBrowserTest("oprera");
		System.out.println(f);
		
		
		
		
		
	}

}
