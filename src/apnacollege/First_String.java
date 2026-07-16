package apnacollege;

import java.util.Scanner;

public class First_String {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter any String you want");

		String s1 = sc.next();
		char ch;
		int count = 0;
		for (int i = 0; i < s1.length(); i++) {
			ch = s1.charAt(i);
			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
				count++;
			}
		}
		System.out.println("no. lowercase of vowel in strin :- " + count);

		sc.close();

	}
}
