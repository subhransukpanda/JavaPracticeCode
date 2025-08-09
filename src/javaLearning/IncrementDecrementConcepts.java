package javaLearning;

public class IncrementDecrementConcepts {

	public static void main(String[] args) {
		
		int a= 10;
		int b = ++a;
		System.out.println(a);//11
		System.out.println(b);//11
		
		double d1 = 123.66;
		double d2 = d1++;
		System.out.println(d1);//124.66
		System.out.println(d2);//123.66
		
		int c = -55;
		int d= c--;
		System.out.println(c);//-56
		System.out.println(d);//-55
		
		char c1= 'a';
		System.out.println(++c1);//b
		System.out.println(c1);//b
		
		int m=0,n=0;
		int ppp = --m * --n * n-- * m--; //-1 * -1 * -1 * -1
		System.out.println(ppp);//1
		System.out.println(m);//-2
		System.out.println(n);//-2
		
		int x1 = 5;
		int y1 = x1++;
		System.out.println(x1);
		System.out.println(y1);
		
		char z1 = 'a';
		System.out.println(z1+1);
		System.out.println(++z1);
		
	}

}
