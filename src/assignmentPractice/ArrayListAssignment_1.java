package assignmentPractice;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ArrayListAssignment_1 {

	public static void main(String[] args) {
		
		ArrayList<String> colors = new ArrayList<String>();
		
		colors.add("white");
		colors.add("black");
		colors.add("yellow");
		colors.add("red");
		colors.add("green");
		colors.add("blue");
		
		System.out.println(colors);
		System.out.println("----------");
		//Print using for Loop
		for(int i =0; i<colors.size(); i++) {
			System.out.println(colors.get(i));
		}
		System.out.println("---------");
		//Using For each Loop
		for(String e : colors) {
			System.out.println(e);
		}
		System.out.println("----------");
		//retrive an element at a specified index from an given arraylist
		
		System.out.println(colors.get(1));//black
		System.out.println(colors.get(2));//yellow
		
		System.out.println("------");
		//update an element in the arraylist
		System.out.println(colors);
		colors.set(4, "orange");
		System.out.println(colors);
		
		System.out.println("------");
		//remove 3rd element from ArrayList
		System.out.println(colors);
		colors.remove(2);
		System.out.println(colors);
		System.out.println("-------");
		
		//Break the loop when searchcolor found
		String searchColor = "orange";
		for(String color : colors) {
			if(color.equals(searchColor)) {
				System.out.println("Found :"+searchColor);
				break;
			}
		}
		
		//reverse this ArrayList
		ArrayList<String> studentNames = new ArrayList<String>();
		
		studentNames.add("varun");
		studentNames.add("reena");
		studentNames.add("naveen");		
		studentNames.add("robin");
		studentNames.add("peter");
		System.out.println(studentNames);
		
		Collections.reverse(studentNames);
		System.out.println(studentNames);
		
		//extract a portion of an ArrayList
		System.out.println(colors);
		ArrayList <String> portion = new ArrayList<>(colors.subList(1, 4));
		System.out.println(portion);
		
		//empty an ArrayList
		ArrayList <String> months = new ArrayList<>();
		months.add("JAN");
		months.add("FEB");
		months.add("MAR");
		System.out.println(months);
		months.clear();
		System.out.println(months);
		
		//trim vitual size
		ArrayList <Character> alphabets = new ArrayList<>();
		alphabets.add('a');
		alphabets.add('b');
		alphabets.add('c');
		alphabets.add('d');
		alphabets.add('e');
		alphabets.trimToSize();
		System.out.println(alphabets.size());
		
		System.out.println("----------");
		//print the elements of arraylist using their position
		for(int i=0; i<colors.size(); i++) {
			System.out.println("Element at Index "+i+" : "+colors.get(i));
		}
			
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
