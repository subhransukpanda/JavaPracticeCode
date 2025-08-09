package javaLearning;

public class LoanTypeExampleWithSwitchCase {

	public static void main(String[] args) {

		String loanType = "education";
		int salary = 30000;
		switch (loanType) {
		case "car":
			System.out.println("car loan applicable");
			break;
		case "housing":

			if (salary < 35000) {
				System.out.println("housing loan is not applicable");
			} else {
				System.out.println("housing loan is applicable");
			}
			break;
		case "personal":
			System.out.println("personal loan applicable");
			break;
		case "education":
			System.out.println("education loan applicable");
			break;

		default:
			System.out.println("please pass the right loan tpe: " + loanType);
			break;
		}

	}

}
