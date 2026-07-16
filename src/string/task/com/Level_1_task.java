package string.task.com;

public class Level_1_task {
	
	public static void main(String[] args) {
		String s = "Shubham";
		
		System.out.println("Length "+s.length());
		System.out.println("Character at 1 index :- "+s.charAt(1));
		try{
		System.out.println("Character at last index :- "+s.charAt(6));
		}
		catch(Exception e){
			e.printStackTrace();
			System.out.println("jane de yrr itana chalta hai");
		}
		System.out.println("uppercase:"+s.toUpperCase());
		System.out.println("Lowercase:"+s.toLowerCase());
		
	}

}
