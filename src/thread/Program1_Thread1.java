package thread;

class MyThreadB extends Thread
{
	@Override
	public void run() {
		//ChromeDriver driver=new ChromeDriver();
		System.out.println(Thread.currentThread().getId());
	}
}

public class Program1_Thread1 {
	public static void main(String[] args) {
		for(int num=1;num<=5;num++)
		{
			MyThreadB obj=new MyThreadB();
			obj.start();
		}
	}
}
