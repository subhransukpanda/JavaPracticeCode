package assignmentPractice;

public class PrintRespectiveAscii {

	public static void main(String[] args) {
//		for(char ch = 'A'; ch <= 'Z'; ch++) {
//			System.out.println(ch +" "+ (int)ch);
//		}
		char ch = 'a';
		while(ch <= 'z') {
			System.out.println(ch+" "+(int)ch);
			ch++;
		}
		for(char numbers = '0'; numbers <= '9'; numbers++) {
			System.out.println(numbers+" "+(int)numbers);
		}
		System.out.println("-------------------");
		char numbers = '0';
		while(numbers <= '9') {
			System.out.println(numbers+" "+(int)numbers);
			numbers++;
		}
		

	}

}
