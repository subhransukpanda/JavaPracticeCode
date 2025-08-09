package javaLearning;

import java.util.ArrayList;

public class ArrayListRemoveConcepts {

	public static void main(String[] args) {
		
		ArrayList<String> empList = new ArrayList<String>();
		empList.add("anil");//0
		empList.add("subham");//1
		empList.add("durga");//2
		empList.add("tom");//3
		empList.add("peter");//4
		empList.add("jacob");//5
		
		System.out.println(empList);
		
		empList.add("azmon");//6
		System.out.println(empList);
		empList.add(7, "geeta");//7
		System.out.println(empList);
		empList.add(0, "prakash");
		System.out.println(empList);
		empList.add(3, "nancy");
		System.out.println(empList);
		empList.remove("azmon");
		System.out.println(empList.get(8));
		System.out.println(empList.size());
		empList.remove(6);
		System.out.println(empList.get(6));
		empList.remove(0);
		System.out.println(empList);
		empList.remove("tom");
		System.out.println(empList.get(4));
		System.out.println(empList);
		empList.add(4, "jacob");
		System.out.println(empList);
		empList.add(5, null);
		System.out.println(empList);
		empList.remove("jacob");
		System.out.println(empList);
		empList.remove("sonaxi");
		System.out.println(empList);
		empList.remove("geeta");
		System.out.println(empList.get(5));
		empList.add(null); //null be added at the end
		System.out.println(empList);
		//empList.remove(null);  //null at lowest index will be removed
		//System.out.println(empList);
		empList.remove(6);
		System.out.println(empList);
		
		ArrayList <Integer> numList = new ArrayList <Integer> ();
		numList.add(1);
		numList.add(3);
		numList.add(2, 4);
		numList.add(3, 3);
		System.out.println(numList);
		//numList.remove(3); // element will be removed based on Index
		//System.out.println(numList);
		numList.remove((Object) 3);   // specific element will be removed by conversion-Object
		System.out.println(numList);
				
		
		
		
		

	}

}
