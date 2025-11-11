package day6;
import java.util.*;
import java.util.Map.*;

public class Program7_Map {
	public static void main(String[] args) {
		HashMap<Integer,String>map = new HashMap<Integer, String>();
		map.put(1, "hello");
		map.put(2, "bye");
		map.put(3, "hey");
		map.put(4, "hi");
		System.out.println(map);
		System.out.println(map.get(2));
		map.remove(3);
		System.out.println(map);
		for(Entry<Integer,String>e:map.entrySet())
		{
			System.out.println(e.getKey()+":"+e.getValue());
		}

	}
}
