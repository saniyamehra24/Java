package thread;

public class Program5_GarbageCollection {
	void hello()
	{
		String obj=new String();
	}
	
	public static void main(String[] args) {
		MyThreadA s1=new MyThreadA();
		s1=null;
		
		MyThreadA s2=new MyThreadA();
		s2=s1;
		
		 Program5_GarbageCollection prog=new  Program5_GarbageCollection();
		 prog.hello();
		
	}
}
