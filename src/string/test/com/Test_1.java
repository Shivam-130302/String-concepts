package string.test.com;
import java.util.Scanner;

public class Test_1 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str ;
		int count= 0;
		System.out.println("Enter any string you want");
		
		str = sc.next();
		
		//String str = "exception";
		String bro = str.toLowerCase();
		char ch;
		System.out.println("Vowel in this string are :-");
		for(int i=0; i<bro.length(); i++) {
			ch= bro.charAt(i);
			if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
				count++;
				System.out.println(ch+" ");
			}
			
		}
		System.out.println("Total no. of vowel "+ count);
		sc.close();
	}

}
