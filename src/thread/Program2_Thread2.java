package thread;

class MyThreadC implements Runnable
{
	public void run() {
		//ChromeDriver driver=new ChromeDriver();
		System.out.println(Thread.currentThread().getId());
	}
}

public class Program2_Thread2 {
	public static void main(String[] args) {
		for(int num=1;num<5;num++)
		{
			MyThreadC obj=new MyThreadC();
			Thread t1=new Thread();
			t1.start();
		}
	}
}
