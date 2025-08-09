package javaLearning;

import java.util.ArrayList;

public class ArrayListConcepts {

	public static void main(String[] args) {
		
		ArrayList ar = new ArrayList(); //raw type
		System.out.println(ar.size());
		ar.add(100);
		ar.add(200);
		ar.add(300);
		System.out.println(ar.size());
		
		ar.add(400);
		ar.add(500);
		System.out.println(ar.size());
		
		ar.add("subhransu");
		ar.add(50.55);
		ar.add('M');
		System.out.println(ar.size());
		
		System.out.println(ar.get(0));
		System.out.println(ar.get(5));
		//System.out.println(ar.get(8));   //IOB
		
		ArrayList <Integer>markList = new ArrayList<Integer>();
		markList.add(65);
		markList.add(90);
		
		ArrayList <Double>bmiList = new ArrayList<Double>();
		bmiList.add(25.50);
		bmiList.add(23.90);
		
		ArrayList <Object>empDataList = new ArrayList<Object>();
		empDataList.add("Subhransu");
		empDataList.add(35);
		empDataList.add(10000.0);
		empDataList.add(true);
		
		ArrayList <String> monthsList = new ArrayList<String>();
		monthsList.add("JAN");
		monthsList.add("FEB");
		
		
		
		
		
		
		
		
		
		
		

	}

}
