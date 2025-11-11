package day5;

public class Program7_StringMethods {
	public static void main(String[] args) {
		String str ="hello world java";
		
		System.out.println(str.charAt(0));
		System.out.println(str.contains("b"));
		System.out.println(str.indexOf('o'));
		System.out.println(str.length());
		System.out.println(str.replace(' ','-'));
		System.out.println(str.substring(6,13));
		
		String str2 ="       hello    world ";
 
		System.out.println("trim:"+ str2.trim());
		System.out.println("stripleading:"+str2.stripLeading());
		System.out.println("striptrailing:"+str2.stripTrailing());
		
		String str3 ="Saniya-Mehra";

		System.out.println(str3.split("-")[1]);

	}

}
