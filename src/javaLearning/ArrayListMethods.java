package javaLearning;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ArrayListMethods {

	public static void main(String[] args) {
		
		//ArraList Literals
		ArrayList<String> browsersList = new ArrayList<String>(Arrays.asList("chrome","firefox","edge","safari"));
		System.out.println(browsersList);
		System.out.println(browsersList.size());
		System.out.println(browsersList.get(3));
		
		//traversing using for each loop
		for(String e : browsersList) {
			System.out.println(e);
		}
		//reversing ArrayList
		ArrayList<String> empList = new ArrayList<String>(Arrays.asList("tom","peter","jacob","nancy"));
		System.out.println(empList);
		Collections.reverse(empList);
		System.out.println(empList);
		
		//Print reverse ArrayList using for Loop
		
		ArrayList<Character> charList = new ArrayList<Character>(Arrays.asList('a','e','i','o','u'));
		System.out.println(charList);
		for(int i=charList.size()-1; i>=0; i--) {
			System.out.print(charList.get(i)+" ");
		}
		System.out.println();
		System.out.println("------------------");
		
		//convert Array to ArrayList
		String months[]= {"JAN","FEB","MAR"};
		List<String> monthsList= Arrays.asList(months);
		System.out.println(monthsList.size());
		
		Integer num[]= {23,66,70,34,12,45,68};
		List<Integer> numberList= Arrays.asList(num);
		System.out.println(numberList.size());
		
		System.out.println("------------");
		
		//reverse a list
		ArrayList <String> stNames = new ArrayList<String>(Arrays.asList("sonu","monu","siku","mukul","bunty"));
		System.out.println(stNames);
		Collections.reverse(stNames);
		System.out.println(stNames);
		for(String e : stNames) {
			System.out.println(e);
		}
		System.out.println("==========");
		
		for(int i=stNames.size()-1; i>=0; i--) {
			System.out.println(stNames.get(i));
		}
		Collections.sort(stNames);
		System.out.println(stNames);
		Collections.swap(stNames, 4, 0);
		System.out.println(stNames);
		
		//Print a list in descending Order
		ArrayList <Integer> wkList= new ArrayList<Integer>(Arrays.asList(33,90,45,66,32,94,0,12));
		System.out.println(wkList);
		Collections.sort(wkList);
		Collections.reverse(wkList);
		System.out.println(wkList);
		
		//Add an element at middle of the list
		int mid = wkList.size()/2;
		wkList.add(mid, 60);
		System.out.println(wkList);
		
		//Replace an element
		wkList.set(5, 200);
		System.out.println(wkList);
		System.out.println(wkList.subList(2, 6));
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
				

	}

}
