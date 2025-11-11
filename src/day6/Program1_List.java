//List is an Interface

package day6;
import java.util.*;
public class Program1_List {
	public static void main(String[] args) {
		List<Integer>list=new ArrayList<Integer>();
		list.add(10);
		list.add(20);
		list.add(30);
		System.out.println(list);
		System.out.println(list.get(0));
		List<Integer>list2=new ArrayList<Integer>();
		list2.add(40);
		list.addAll(list2);
		System.out.println(list);
		System.out.println(list.contains(60));
		System.out.println(list.indexOf(10));
		
		list.remove(0);
		
		System.out.println(list.isEmpty());
		System.out.println(list.size());
	}
}
