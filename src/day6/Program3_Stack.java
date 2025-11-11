package day6;
import java.util.*;
public class Program3_Stack {
	public static void main(String[] args) {
		String s="[][][";
		Stack<Character>st=new Stack<>();
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i)=='[')
				st.push('[');
			else
				st.pop();
		}
		if(!st.isEmpty())
		{
			System.out.println("Not valid");
		}
		else
			System.out.println("Valid");
	}

}
