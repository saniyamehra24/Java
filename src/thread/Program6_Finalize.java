package thread;

public class Program6_Finalize {
	protected void finalize()
	{
		System.out.println("Garbage collection called");
	}
	
	public static void main(String[] args) {
		 Program6_Finalize obj=new  Program6_Finalize();
		 obj.finalize();
	}
}
