package javaLearning;

public class EnvironmentExampleWithSwitchCase {

	public static void main(String[] args) {
		
		String environment = "PROD  ";
		
		switch (environment.trim().toLowerCase()) {
		case "qa":
			System.out.println("run test cases in qa");
			break;
		case "stage":
			System.out.println("run test cases in stage");
			break;
		case "dev":
			System.out.println("run test cases in dev");
			break;
		case "uat":
			System.out.println("run test cases in uat");
			break;
		case "prod":
			System.out.println("run test cases in prod");
			break;

		default:
			System.out.println("please choose the correct environment "+environment);
			break;
		}
		
	}

}
