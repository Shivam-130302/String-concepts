package string.test.com;


public class Reverse_Sentences {
	
	public static void main(String[] args) {
		String str = "I AM SHIVAM";
		String [] bro = str.split(" ");
		
		for(int i = bro.length-1; i>=0; i-- ) {
			System.out.print(bro[i]+" ");
		}
	}

}
