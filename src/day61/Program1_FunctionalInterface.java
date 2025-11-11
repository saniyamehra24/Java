package day61;

interface ITest
{
	int sum(int num1,int num2);
	//int sub();
}

public class Program1_FunctionalInterface {
	public static void main(String[] args) {
		ITest obj=(a,b)->{
			return a+b;
		};
		System.out.println(obj.sum(10, 20));
	}
}
