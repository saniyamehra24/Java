package selenium_Day11;

public class Program4_Exception {
	public static void main(String[] args) {
		try {
			System.out.println("Hello");
			int num=100/0;
			System.out.println("Bye");
		}
		catch(Exception ex) {
			System.out.println(ex.getMessage()+"EXCEPTION");

		}
	}
}
