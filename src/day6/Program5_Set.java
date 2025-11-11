package day6;
import java.util.*;

public class Program5_Set {
	public static void main(String[] args) {
		HashSet<Integer>setA= new HashSet<Integer>();
		setA.add(10);
		setA.add(20);
		setA.add(30);
		setA.add(50);
		setA.add(40);
		System.out.println(setA);
		
		HashSet<Integer>setB= new HashSet<Integer>();
		setB.add(10);
		setB.add(20);
		setB.add(40);
		System.out.println(setB);
		
		HashSet<Integer>Union= new HashSet<Integer>(setA);
		Union.addAll(setB);
		
		System.out.println(Union);

		
		HashSet<Integer>Intersection= new HashSet<Integer>(setA);
		Intersection.retainAll(setB);
		
		System.out.println(Intersection);

		
		HashSet<Integer>difference= new HashSet<Integer>(setA);
		difference.removeAll(setB);
		System.out.println(difference);

		Iterator<Integer>it=Union.iterator();
		while(it.hasNext());
			System.out.println(it.next()+" ");
		System.out.println();
		
		for(Integer num:Union)
			System.out.print(num+" ");

	}
}
