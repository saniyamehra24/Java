//Aa 65:97
//Bb 66:98

package testingpractice2;

import java.util.Scanner;

public class Question3 {
	
	static void print(char ans1, char ans2)
	{
		
		if ((ans1>='A' && ans1<='Z')||(ans2>='a' && ans2<='z'))
		{
			System.out.println(ans1 +","+ ans2 + ","+ (int)ans1+":" + (int)ans2);

		}
	}
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter first character");
		char ans1= sc.next().charAt(0);
		
		System.out.print("Enter second character");
		char ans2= sc.next().charAt(0);
		
		print(ans1,ans2);
		
		sc.close();
	}
}
