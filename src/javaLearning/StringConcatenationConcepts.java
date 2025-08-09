package javaLearning;

public class StringConcatenationConcepts {

	public static void main(String[] args) {
		
		
		
		int a1 = 50;
		int a2 = 150;
		String s1 = "Hello";
		String s2 = "World";
		System.out.println(s1+s2+a1+a2);
		System.out.println(a1+a2+s1+s2);
		System.out.println(s1+a1+a2+s2);
		System.out.println(a1+s1+s2+a2);
		
		float f1 = 33.72f;
		float f2 = 50.99f;
		
		System.out.println(f1+f2+s1+s2);
		System.out.println(s1+s2+(f1+f2));
		
		char c1 = 'a';
		char c2 = 'b';
		System.out.println(s1+s2+c1+c2);
		System.out.println(c1+c2+s1+s2);
		
		System.out.println(a1-a2);
		System.out.println(a2/a1);
		System.out.println(a2*a1);
		System.out.println(a2%a1);
		System.out.println("-------------");
		
		System.out.println(c1+c2);
		System.out.println(c2-c1);
		System.out.println(c2/c1);
		System.out.println(c2*c1);
		System.out.println(c2%c1);
		
	    System.out.println(s1+s2+true+false); //here + is considered as concatenation
	    //System.out.println(true+false+s1+s2);// + operator can not be performed on boolean
	    
	    System.out.println(s1+s2+'a'+'b');
	    System.out.println('a'+'b'+s1+s2);
	    System.out.println(s1+'0');
	    System.out.println("****************");
	    
	    System.out.println(0/1);//0
	    System.out.println(0/5);//0
	    //System.out.println(0/0);Arithmetic Exception like 5/0 (any number divided by 0
	    
	    System.out.println(0.0/5);//0.0
	    System.out.println(0/5.0);//0.0
	    System.out.println(0.0/5.0);//0.0
	    System.out.println(1.0/1.0);//1.0
	    
	    System.out.println(1/0.0);//infinity
	    System.out.println(1.0/0.0);//infinity
	    System.out.println(1/0.0);//infinity
	   
	    System.out.println(1.0/0);//infinity
	    System.out.println(0.0/0.0);//NaN -> NOt A Number
	    System.out.println(0/0.0);//NaN
	    System.out.println(0.0/0);
	    
	    //System.out.println(1/0); //AE
			
	    //System.out.println(0/0); //AE
	    
	    //System.out.println('a'/0);//AE
	    
	    byte b1 = 125;
	    byte b2 = 126;
	    int b3 = b1+b2;
	    int b4 = b1-b2;
	    System.out.println(b3);
	    System.out.println(b4);
	    
	    System.out.println(9/2);//4
	    System.out.println(9f/2f);//4.5
	    System.out.println(9%2);//1
	    System.out.println(9f%2f);//1.0
	    
	    byte h1 = 033;
	    System.out.println(h1);//0*8^2 + 3* 8^1 + 3 * 8^0 = 0+24+3=27
	    
	    byte h2 = 0111;
	    System.out.println(h2);//73
	    
	    

	}

}
