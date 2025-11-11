package day5;

public class Program6_StringImmutable {
	public static void main(String[] args) {
		String str1 ="hello";
		str1=str1.concat("java");
		//str1.concat("java");
		//str1="bye";
		System.out.println(str1);
	}
}
