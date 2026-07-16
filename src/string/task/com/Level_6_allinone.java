package string.task.com;

public class Level_6_allinone {
	public static void main(String[] args) {
		String s = " Shivam Is Very Good Coder ";
		System.out.println(s.trim());
		System.out.println(s.replace("Shivam", "Shubham"));
		String[] words = s.split(" ");
		for (String String : words) {
			System.out.println(String);
		}
		System.out.println(words.length);
		System.out.println(s.equals("Shubham Is Very Good Coder"));
		System.out.println(s.contains("Very"));
		System.out.println(s.startsWith(" Shivam"));
		System.out.println(s.endsWith(" "));
		System.out.println(s.equalsIgnoreCase(" shivam is very good coder "));
		
		int year = 2025;
		boolean learning = true;
		String result = "In "+String.valueOf(year);
		String result2 ="  learing java = "+ String.valueOf(learning) ;
		System.out.println("result = "+ result);
		System.out.println("result2 = "+result2);
		
		
		System.out.println(result.concat(result2));
		
	}

}
