package javaLearning;

public class IncrementDecrementPractice {

	public static void main(String[] args) {
		
		int i = 11;
		
		i = i++ + ++i;
		System.out.println(i);//11 +13=24
		
		int a = 11, b = 22, c;
		
		c = a + b + a++ + b++ + ++a + ++b; //11+22+11+22+13+24                       //a=13,b=24
		
		System.out.println("a="+a);//13
		System.out.println("b="+b);//24
		System.out.println("c="+c);//103
		
		int i1 = 0;
		
		i = i1++ - --i1 + ++i1 - i1--; //0-0+1-1                     //i=1
		System.out.println(i1);//0
		
		boolean b1 = true;
		//b1++;//wrong->can not perform ++ on boolean
		System.out.println(b1);
		
		int i2 = 1, j = 2, k = 3;
		int m = i2-- - j-- - k--;   //1-2-3
		System.out.println("i2="+i2);//0
		System.out.println("j="+j);//1
		System.out.println("k="+k);//2
		System.out.println("m="+m);//-4
		
		int a2 = 1, b2 = 2;
		int i3 = 1, j3 = 2, k3 = 3;
		int m3 = i3-- - j3-- - k3--;   //1-2-3
		System.out.println("i3="+i3);//0
		System.out.println("j3="+j3);//1
		System.out.println("k3="+k3);//2
		System.out.println("m3="+m3);//-4
		
		System.out.println(--b2 - ++a2 + ++b2 - --a2);// 1-2+2-1=0
		
		int i4 = 19, j4 = 29, k4;
		
		k4 = i4-- - i4++ + --j4 - ++j4 + --i4 - j4-- + ++i4 -j4++;  //19-18+28-29+18-29+19-28= -20
		
		System.out.println("i4="+i4);//19
		System.out.println("j4="+j4);//29
		System.out.println("k4="+k4);//-20
		
		//int i5 = 11;
		
		//int j5 = --(i5++);//increment/decrement can not performed on a expression
		
		int p = 0, q = 0;
		int r = --p * --q * p-- * q--;//-1 * -1 * -1 * -1=1
		System.out.println(r);
		
		int a3 = 1;
		
		a3 = a3++ + ++a3 * --a3 - a3--;//1 + 3 * 2-2=5
		System.out.println(a3);
		
		//int a4 = 11++; // ++ / -- can not be applied on values
		
		int ch = 'A';
		
	    System.out.println(ch++);//65
	    
	    char ch1 = 'A';
	    
	    System.out.println(++ch1);
	    
	    double d = 1.5, D = 2.5;
	    System.out.println(d++ + ++D);//5.0
		
		
		
		
		
		
		
		
		
		
	
		
		
	}

}
