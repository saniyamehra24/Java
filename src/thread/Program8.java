package thread;

import java.util.Arrays;

public class Program8 {
	public static void main(String[] args) {
		int[]arr= {10,20,30,40,50};
		for(int i=0;i<=arr.length;i++)
		{
			for(int j=i;j<=arr.length;j++)
			{
				int[]a=Arrays.copyOfRange(arr, i, j);
				for(int num:a)
				
					System.out.print(num+" ");
				System.out.println();
				
			}
		}
	}
}
