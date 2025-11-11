//the day today is warm => eht yad yadot si mraw

package day5;

public class Program11_Strings {
	public static void main(String[] args) {
		String s ="the day today is warm";
		String string="";
		for(int i=0;i<s.length();i++)
		{
			String s1="";
			s1+=s.charAt(i);
			if(s.charAt(i)==' ')
			{
				for(int j=s1.length()-1;j>=0;j--)
				{
					string+=s1.charAt(j);
				}
			}
			
			
		}
	}
}
