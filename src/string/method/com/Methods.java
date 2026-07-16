package string.method.com;

public class Methods {

	public static void main(String[] args) {
		// Returns number of characters in the string.
		// length()
		System.out.println("Returns number of characters in the string.");
		String s = "shivam";
		System.out.println(s.length());

		System.out.println("--------------------------------------------");

		// Returns character at a given position (index starts from 0).
		// charAt(index)
		System.out.println("Returns character at a given position (index starts from 0).");
		String s2 = "shivam";
		System.out.println(s2.charAt(3));

		System.out.println("---------------------------------------------");

		// Returns part of the string from start index to end-1.
		// substring(start, end)
		System.out.println("Returns part of the string from start index to end-1.");
		String s3 = "shivam";
		System.out.println(s3.substring(2));

		System.out.println("---------------------------------------------");

		// Checks if two strings are exactly the same.
		// equals(str2)
		System.out.println("Checks if two strings are exactly the same.");
		String s4 = "shivam";
		String s5 = "SHIVAM";
		System.out.println(s4.equals(s5));

		System.out.println("----------------------------------------------");

		// Checks equality ignoring case.
		// equalsIgnoreCase(str2)
		System.out.println("Checks equality ignoring case.");
		System.out.println(s4.equalsIgnoreCase(s5));

		System.out.println("-----------------------------------------------");

		// Converts all characters to uppercase or lowercase.
		// toUpperCase() / toLowerCase()
		System.err.println("toUpperCase() / toLowerCase()  Converts all characters to uppercase or lowercase");
		System.out.println(s4.toUpperCase());
		System.out.println(s5.toLowerCase());

		System.out.println("--------------------------------------------------");

		// Joins two strings.
		// concat(str2)
		System.out.println("join two String");
		String s6 = " Mahajan";
		System.out.println(s4.concat(s6));

		System.out.println("--------------------------------------------------");

		// Checks if a substring exists inside the string.
		// contains(str)
		System.out.println("Checks if a substring exists inside the string.");
		String s7 = " shivam is good java coder ";
		System.out.println(s7.contains("Java"));

		System.out.println("--------------------------------------------------");

		// Checks how the string begins or ends
		// startsWith(str) / endsWith(str)
		System.out.println("Checks how the string begins or ends");
		System.out.println(s7.startsWith("shivam"));
		System.out.println(s7.endsWith("coderr"));

		System.out.println("-------------------------------------------------");

		// Finds the position of first or last occurrence
		// indexOf(char or str) / lastIndexOf(char or str)
		System.out.println("Finds the position of first or last occurrence");
		System.out.println(s6.indexOf('a'));
		System.out.println(s6.lastIndexOf('a'));

		// Removes spaces from start and end.
		// trim()
		System.out.println("Removes spaces from start and end.");
		System.out.println(s7.trim());

		System.out.println("------------------------------------------------");

		// Replaces all old characters or substrings with new ones.
		// replace(old, new)
		System.out.println("Replaces all old characters or substrings with new ones.");
		System.out.println(s7.replace("shivam", "shiva"));

		System.out.println("-------------------------------------------------");

		// Breaks the string into parts using a separator.
		// split(delimiter)
		System.out.println("Breaks the string into parts using a separator.");
		String[] santance = s7.split(" ");
		for (int i = 0; i < santance.length; i++) {
			System.out.println(santance[i]);
		}

		System.out.println("-------------------------------------------------");

		// isEmpty() :-Checks if string has no characters.
		// isBlank() :-Check if string has no characters and check even space also.
		System.out.println("Checks if string has no characters.");
		String s8 = " ";
		System.out.println(s8.isEmpty());
		System.out.println(s8.isBlank());

		System.out.println("-------------------------------------------------");

		// Compares two strings lexicographically (alphabet order).Returns:
		// 0 → both same
		// +ve → first > second
		// -ve → first < second
		// compareTo(str2)
		System.out.println("Compares two strings lexicographically (alphabet order)");
		System.out.println("apple".compareTo("apple"));

		// Converts string into a character array
		// toCharArray()
		System.out.println("Converts string into a character array");
		char[] ch = "java".toCharArray();

		for (char c : ch) {
			System.out.println(c);
		}

		System.out.println("--------------------------------------------------");

		// Converts other types (int, float, etc.) to String.
		// valueOf(anyType)
		System.out.println("Converts other types (int, float, etc.) to String.");
		int num = 100;
		String str = String.valueOf(num);
		System.out.println(str);

		char[] a = str.toCharArray();
		for (char c : a) {

			System.out.println(c);

		}
		
		
		

	}

}
