package string.test.com;

import java.util.Arrays;
class storage{
	char key;
	int value;
	public storage(char key, int value) {
		super();
		this.key = key;
		this.value = value;
	}
	@Override
	public String toString() {
		return "storage [key=" + key + ", value=" + value + "]";
	}
	
}

public class Anagram_Check {
	
	static char ch[]=null;
	static char ch2[]=null;
	
	public static boolean checkanagram(storage st1[] , storage st2[]) {
		int count= 0;
		
		for (int i = 0; i < st1.length && i<st2.length; i++) {
			if (st1[i].value==st2[i].value) {
				count++;
			}
			
		}
		if (count == st1.length) {
			return true;
		}
		
		
		
		return false;
		
	}
	
	
	
	
	public static void sort(char ch[]) {
		
		for(int i = 0; i<ch.length-1; i++ ) {
			for(int j = 0; j<ch.length-1-i; j++) {
				
				if (ch[j]>ch[j+1]) {
					char temp=ch[j];
					ch[j]=ch[j+1];
					ch[j+1]=temp;
				}
			
				
			}
			
			
		}


	}
	public static int getfrec(char c, String str ) {
		
		int count = 0;
		for (int i = 0; i < str.length(); i++) {
			if (str.charAt(i)==c) {
				count++;
			}
			
		}
		
		
		
		return count;
	}
	
	
	public static void main(String[] args) {
		
		
		
		
		String str = "listen";
		
		 ch= str.toCharArray();
		 
		 sort(ch);
		 
		  storage st[]=new storage[ch.length];
		  
		 for (int i = 0; i < ch.length; i++) {
			 
			int freq = getfrec(ch[i], str);
			//System.out.println("char :- "+ch[i]+" "+"freq :- "+freq);
			st[i]=new storage(ch[i],freq);
		}
		 
		
		 
		 
		 
		System.out.println(ch);
		
		String str2 = "silent";
		
		ch2 = str2.toCharArray();
		
		sort(ch2);
		storage st2[]=new storage[ch2.length];
		
		for (int i = 0; i < ch2.length; i++) {
			int freq2 = getfrec(ch2[i], str2);
			st2[i]=new storage(ch2[i], freq2);
		}
		boolean checkanagram = checkanagram(st, st2);
		
		if (checkanagram==true) {
			System.out.println("both strings are anagram");
			
		} else {
			System.out.println("both strings are not anagram");
		}
		
//		
//		if(str.length() != str2.length()) {
//			System.out.println("this are not a anagram");
//		}else {
//		
//		char a[]=str.toCharArray();
//		char b[]=str2.toCharArray();
//		
//		Arrays.sort(a);
//		Arrays.sort(b);
//		
////		for(int i=0; i<a.length; i++) {
////			
////			for(int j=0; j<b.length; i++) {
//				
//				if (Arrays.equals(a, b)) {
//					
//					System.out.println("listen and silent are Anagram");
//					
//				} else {
//					
//					System.out.println("listen and silent are not a Anagram");
//
//				}
//		}
//				
			}
//		}
		
//	}

}
