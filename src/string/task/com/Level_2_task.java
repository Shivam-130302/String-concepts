package string.task.com;

public class Level_2_task {
	public static void main(String[] args) {
		
		String s = "Learning Java Is Fun";
		String s2 =  "learning java is fun";
	    System.out.println(s.equals(s2));
	    System.out.println(s.equalsIgnoreCase(s2));
	    System.out.println(s.contains("Java"));
	    System.out.println(s.startsWith("Learn"));
	    System.out.println(s.endsWith("Fun"));
		
	}

}
