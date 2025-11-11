//Remove Duplicacy in Array

package day6;
import java.util.*;
public class Program6_Set {
	public static void main(String[] args) {
		HashSet<Integer>setA= new HashSet<Integer>();
		int a[]= {1,2,2,5,10};
		
		for(int i=0;i<a.length;i++)
		{
			setA.add(a[i]);
		}
		System.out.println(setA);
	}
}
