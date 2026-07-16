package stringbuffer.com;

public class Stringbuffer {
	
	public static void main(String[] args) {
		
		String s1 = "hello";
		
		System.out.println(s1.concat(" world"));
		
		StringBuffer str= new StringBuffer(" shivam");
		str.append(" mahajan ");
		System.out.println(str);
		
		System.out.println("---------------------------------");
			
	//	System.out.println(str.reverse());
		
		System.out.println("----------------------------------");
		
		System.out.println(str.insert(0, s1));
		
		System.out.println("----------------------------------");
		
		System.out.println(str.replace(0, 5, "hey"));
		
		System.out.println("-----------------------------------");
		
		System.out.println(str.delete(0, 3));
		
		System.out.println("-----------------------------------");
		
		System.out.println(str.length());
		
		System.out.println("-----------------------------------");
		
		System.out.println(str.capacity());
		
		System.out.println("------------------------------------");
		str.ensureCapacity(64);
		System.out.println(str.capacity());
		
		System.out.println("-------------------------------------");
		str.setLength(20);
		System.out.println(str.length());
		
		System.out.println("-------------------------------------");
		String sb =  str.toString();
		System.out.println(sb);
		
		
		
	}

}
