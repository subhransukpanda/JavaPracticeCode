package javaLearning;

import java.util.ArrayList;

public class ArrayListTraversing {

	public static void main(String[] args) {
		
		ArrayList<Integer> markList = new ArrayList<Integer>();
		markList.add(100);
		markList.add(200);
		markList.add(300);
		markList.add(400);
		markList.add(500);
		
		System.out.println(markList.size());
		System.out.println(markList);
		System.out.println(markList.get(4));
		System.out.println("-------------");
		
		//Using For each Loop		
		for(Integer e : markList) {
			System.out.println(e);
		}		
		System.out.println("=============");
		for(int e : markList) {          //int can also use
			System.out.println(e);
		}
		System.out.println("-----------");
		//Using for loop
		for(int i=0; i<markList.size(); i++) {
			System.out.println(markList.get(i));
				if(markList.get(i).equals(300)) {
					System.out.println("HII");
					break;
				}
		}
		
		ArrayList <String> monthsList = new ArrayList<String>();
		monthsList.add("JAN");
		monthsList.add("FEB");
		monthsList.add("DEC");
		
		for(String e : monthsList) {
			System.out.println(e);
		}
		
		ArrayList <Object>empDataList = new ArrayList<Object>();
		empDataList.add("Subhransu");
		empDataList.add(35);
		empDataList.add(10000.0);
		empDataList.add(true);
		empDataList.add('M');
		
		for(Object e : empDataList) {
			System.out.println(e);
				if(e.equals(35)) {
					System.out.println("Employee can cast his/her vote");
					break;
				}
		}
			
		
			}

}
