package stringbuffer.com;

public class Level_1_task {
	public static void main(String[] args) {
		StringBuffer str = new StringBuffer(" shivam");
		str.append(" Pune");
		System.out.println(str);
		str.insert(0, 22);
		System.out.println(str);
		str.replace(2, 9, " raj");
		System.out.println(str);
		str.delete(8, 11);
		System.out.println(str);
		str.reverse();
		System.out.println(str);
		
		
	}

}
