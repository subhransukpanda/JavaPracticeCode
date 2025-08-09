package assignmentPractice;

public class PrintVowelsUsingLoops {

	public static void main(String[] args) {
		char alphabets = 'a';
		while(alphabets <= 'z') {
			if(alphabets =='a'||alphabets =='e'||alphabets =='i'||alphabets =='o'||alphabets =='u') {
				System.out.println(alphabets);
			}
			alphabets++;
		}
		System.out.println("-----------");
		//using for loop
		for(char ch = 'a'; ch <= 'z'; ch++) {
			if(ch == 'a'|| ch == 'e'|| ch =='i'|| ch=='o'|| ch=='u') {
				System.out.println(ch);
			}
		}

	}

}
