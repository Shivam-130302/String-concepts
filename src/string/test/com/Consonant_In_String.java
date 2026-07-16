package string.test.com;

public class Consonant_In_String {
	public static void main(String[] args) {
		String str = "Exception";
		String bro = str.toLowerCase();
		char  ch;
		int count =0;
		for(int i=0; i<bro.length(); i++) {
			ch=bro.charAt(i);
			if(ch!='a'&& ch!='e'&& ch!='i' && ch!='o' && ch!='u') {
				count++;
				System.out.println("consonant :- " + ch );
				
			}
			
		}
		System.out.println("total consonant :- "+count);
	}

}
