//Count words

// s = Saniya Mehra

package day5;

public class Program8_String {
	public static void main(String[] args) {
		int count=1;
		String s = "Saniya Mehra";
		for(int i=0;i<s.length();i++)
		{
			if(s.charAt(i)==' ')
			{
				count++;
			}
		}
		System.out.println(count);
	}

}
