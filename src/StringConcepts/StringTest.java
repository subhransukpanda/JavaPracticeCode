package StringConcepts;

import java.util.Arrays;

public class StringTest {

	public static void main(String[] args) {
		
		String s =  "testing";
		System.out.println(s);
		String s1 = new String("testing");
		String s2 = "testing";
		
		System.out.println(s==s1);
		System.out.println(s==s2);
		System.out.println(s.equals(s1));
		
		String z = "testing";
		z= z.concat("automation");
		System.out.println(z);
		
		String r = "   cypress   ";
		System.out.println(r.trim());
		System.out.println(r);
		
		String s3 = "this is my java code and i am so happy and i am so cool";
		System.out.println(s3.charAt(7));
		System.out.println(s3.indexOf("i"));
		System.out.println(s3.indexOf("i", s3.indexOf("i")+1));//2nd occurence
		System.out.println(s3.indexOf("i", s3.indexOf("i", s3.indexOf("i")+1)+1 ));//3rd occurence
		System.out.println(s3.indexOf("i", s3.indexOf("i", s3.indexOf("i", s3.indexOf("i")+1)+1 )+1));//4 th occurence
		System.out.println("------------");
		for(int m = 0; m < s3.length(); m++) {
			if(s3.charAt(m)=='i') {
				System.out.println(m);
			}
		}
		
		System.out.println(s3.indexOf("titu"));
		
		String dob = "01-01-1990";
		System.out.println(dob.replace("-", "/"));
		
		String s4 = "your username is titu and pws is titu123";
		System.out.println(s4.substring((s4.indexOf("is")+3),s4.indexOf("titu")+4));
		System.out.println(s4.contains("Titu"));
		
		String lang = "JAVA_PYTHON_RUBY_JAVASCRIPT";
		String lg[] = lang.split("_");
		System.out.println(lg.length);
		System.out.println(Arrays.toString(lg));
		for(String e : lg) {
			System.out.println(e);			
		}
		
		String top = s4.split("is")[1].trim().substring(0, 4);
		System.out.println(top);
		
		
	
		
		
				
		
		
		
		
		
		
		

		
		
		
		
		
		

	}

}
