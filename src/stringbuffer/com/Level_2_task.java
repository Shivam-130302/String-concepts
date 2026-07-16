package stringbuffer.com;

public class Level_2_task {

	public static void main(String[] args) {

		StringBuffer str = new StringBuffer("Learning");

		System.out.println(str.charAt(3));
		str.setCharAt(7, 'Z');
		System.out.println(str);
		str.deleteCharAt(0);
		System.out.println(str);

		StringBuffer s1 = new StringBuffer("JavaBuffer");
		

		for (int i = 0; i < s1.length(); i++) {
			char ch = s1.charAt(i);

			if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' || ch == 'A' || ch == 'E' || ch == 'I'
					|| ch == 'O' || ch == 'U') {

				s1.deleteCharAt(i);
				i--; // move index back since string shrinks
			}
		}
		System.out.println(s1);

	}

}
