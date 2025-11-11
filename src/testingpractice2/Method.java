package testingpractice2;

public class Method {
	static boolean checkEligibility(int age)
	{
		if(age>=18)
			return true;
		else
			return false;
	}
	public static void main(String[] args)
	{
		boolean resultA= checkEligibility(18);
		boolean resultB= checkEligibility(15);
		System.out.println(resultA);
		System.out.println(resultB);
	}

}
