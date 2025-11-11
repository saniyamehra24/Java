package javatopics;

public class Program5_Regex {
	public static void main(String[] args) {
		String email1="abc@gmail.in";
		String email2="abcd@gmail2.com";
		String regex = "^[a-zA-Z]{3,6}[@][a-z]{5}[.]com$";
		
		System.out.println(email1.matches(regex));
	}
}
