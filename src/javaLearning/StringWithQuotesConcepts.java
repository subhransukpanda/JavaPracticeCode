package javaLearning;

public class StringWithQuotesConcepts {

	public static void main(String[] args) {
		
		String str = "I love \"java\" and its concepts";
		System.out.println(str);
		
		String str1 = "This is my \"java\" code and \"selenium\" code";
		System.out.println(str1);
		
		String userName = "admin";
		String password = "admin123";
		String url = "https//"+userName+":"+password+"@abc.com/login.html";
		System.out.println(url);
		
		//a[text()='subhransu']
		//a[text()="subhransu"]
		
		String username = "subhansu";
		String xpath = "a[text()='"+username+"']";
		String xpath1 = "a[text()=\""+username+"\"]";
		System.out.println(xpath);
		System.out.println(xpath1);
		
		
		
				
		
			
	}

}
