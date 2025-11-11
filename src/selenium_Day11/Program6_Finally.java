package selenium_Day11;

public class Program6_Finally {
	public static void main(String[] args) {
		try {
			System.out.println("Hello");
			int num=100/0;
		}
		catch(Exception ex) {
			System.out.println(ex.getMessage());
			System.exit(0);
		}
		finally {
			System.out.println("I will always execute");
		}
	}
}
