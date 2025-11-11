package selenium_Day11;

import java.rmi.AccessException;

public class Program5_MultipleCatch {
	public static void main(String[] args) {
		try {
			System.out.println("Hello");
			int num[]= {10,20,30,40};
			System.out.println("Bye");
		}
		catch(ArithmeticException ex) {
			System.out.println("Specificic Exception");

		}
		catch(Exception ex) {
			System.out.println("Generic Exception");
		}
		

		}
}
