package selenium_Day11;

public class Program7_Throws {
	
	static void checkAge(int age) throws Exception{
		if(age<18)
			throw new Exception("UNDERAGE");
	}
	
	public static void main(String[] args) throws Exception {
		checkAge(16);
	}
}
