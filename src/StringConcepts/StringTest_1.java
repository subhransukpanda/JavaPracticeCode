package StringConcepts;

import java.util.Arrays;

public class StringTest_1 {

	public static void main(String[] args) {

		String s = "this is my java code and i love java and i am so cool";
		
		//index of i
		System.out.println(s.indexOf("i"));// 1st-2
		System.out.println(s.indexOf("i", s.indexOf("i")+1));//2nd-5
		System.out.println(s.indexOf("i", s.indexOf("i", s.indexOf("i")+1)+1));//3rd-25
		System.out.println(s.indexOf("i", s.indexOf("i", s.indexOf("i", s.indexOf("i")+1)+1)+1));//4th-
		System.out.println("-------------");
		
		for(int m=0; m<s.length(); m++) {
			if(s.charAt(m)=='i') {
				System.out.println(m);
			}
		}
		
		String mg = "learning is java";
//		System.out.println(mg.substring(7));
		System.out.println(mg.substring(mg.indexOf("is")+3, mg.length()));
		
		System.out.println(mg.contains("java"));
		
		String p1 = "subhransu testing";
		String p2 = "Subhransu testing";
		System.out.println(p1.equals(p2));
		System.out.println(p1.equalsIgnoreCase(p2));
		
		String top = "JAVA_PAYTHON_RUBY_JAVASCRIPT";
		String topArr[] = top.split("_");
		System.out.println(topArr.length);
		System.out.println(Arrays.toString(topArr));
		
		
	}

}
