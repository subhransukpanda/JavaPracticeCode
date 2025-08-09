package classandobjectsconcepts;

public class EmployeeTest {
	
	public int getEmployeeMarks(String empName) {
		
		System.out.println("getting marks of Employee ..."+empName);
		int marks = -1;
		
		switch (empName.trim().toLowerCase()) {
		case "neelam":
			marks = 90;
			break;
		case "mitaj":
			marks = 95;
			break;
		case "ravi":
			marks = 80;
			break;
		case "naveen":
			marks = 10;
			break;

		default:
			System.out.println("Employee not found ...... "+empName);
			break;
		}
		
		return marks;
		
		
	}
	

	public static void main(String[] args) {
		
		EmployeeTest e1 = new EmployeeTest();
	    int marks = e1.getEmployeeMarks(" NAVEEN ");
	    System.out.println(marks);
	    
	    if(marks>=0) {
	    	System.out.println("Print mark sheet");
	    }
	

	}

}
