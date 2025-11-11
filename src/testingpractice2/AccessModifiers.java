package testingpractice2;

class UserData{
	private int privateNum;
	int defaultNum;
	protected int protectedNum;
	public int publicNum;
	
	int getPrivateNum()
	{
		return privateNum;
	}
}

class UserData1 extends UserData
{
	void print()
	{
		System.out.println(privateNum);
	}
}

public class AccessModifiers {
	public static void main(String[] args) {
		UserData obj = new UserData();
	}
}

