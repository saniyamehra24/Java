// HELLO12BYE5 => 8
public class Program12_String {
	public static void main(String[] args) {
		String s="HELLO12BYE5";
		int sum=0;
		for(int i=0;i<s.length();i++)
		{
			char ch = s.charAt(i);
			if(s.charAt(i)>='0' && s.charAt(i)<='9')
			{
				sum+=ch-'0';
			}
		}
		System.out.println(sum);
	}
}
