package javaLearning;

import java.util.Arrays;

public class ArraysConcept_2 {

	public static void main(String[] args) {
		
		int arr[]=new int[5];
		System.out.println(arr);
		System.out.println(arr[0]);
		System.out.println(arr[4]);		
		System.out.println(Arrays.toString(arr));
		System.out.println(arr.length);
		
		double d[] = new double[2];
		d[0]= 1.0;
		d[1]=2.0;
		System.out.println(Arrays.toString(d));
		
		char ch[]=new char[3];
		ch[0]='2';
		ch[1]='a';
		System.out.println(Arrays.toString(ch));
		
		String browsers[]= new String[3];
		browsers[0]="chrome";
		browsers[1]="safari";
		browsers[2]="firefox";
		System.out.println(Arrays.toString(browsers));
		
		System.out.println("-------------------");
		
		for(String e : browsers) {
			System.out.println(e);
				if(e.equals("safari")) {
					System.out.println("launch safari");
					break;
				}
		}
		
		System.out.println("--------------");
		
		Object emp[]=new Object[5];
		emp[0]= "prakash";
		emp[1]= 45;
		emp[2]= 'm';		
		emp[3]= 10000.0;
		emp[4]= true;
		
		int count= 0;
		for(Object e : emp) {
			System.out.println(count+"="+e);
			count++;
		}
		System.out.println("------------");
		
		//Reverse order with index based
		
		for(int i=emp.length-1; i>=0; i--) {
			System.out.println(i+"="+emp[i]);
		}
		
		System.out.println("------------");
		//Object array literals
		
		Object player[]= {"Dhoni",38,120.45,'M',true};
		System.out.println(Arrays.toString(player));
		for(Object e : player) {
			System.out.println(e);
		}
		
		//Default values
		char ch1[]= new char[4];
		ch1[0]='a';
		System.out.println(Arrays.toString(ch1));
		
		System.out.println("---------");
		
		//Replacing value in array
		
		int number[]= {12,45,67,45,56};
		System.out.println(Arrays.toString(number));
		number[0] = 100;
		System.out.println(Arrays.toString(number));
		
		
		
		
		
		
		
		
		

	}

}
