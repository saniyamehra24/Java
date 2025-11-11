package thread;

class MyThreadA extends Thread
{
	@Override
	public void run() {
		//ChromeDriver driver=new ChromeDriver();
		System.out.println("Bye");
	}
}

public class Program3_Thread3 {
	public static void main(String[] args) throws InterruptedException {
		System.out.println("Hello");
			MyThreadA obj=new MyThreadA();
			Thread t1=new Thread(obj);
			t1.start();
			t1.join();
			System.out.println("END");
	}
}
