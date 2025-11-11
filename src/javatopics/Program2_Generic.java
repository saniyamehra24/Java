package javatopics;

import java.util.ArrayList;
import java.util.List;

class Practice<Generic>
{
	void add(Generic value1,Generic value2)
	{
		System.out.println(value1+" "+value2);
	}
	
	void sub(List<?>list)
	{
		System.out.println(list.get(0));

	}
}

public class Program2_Generic {
	public static void main(String[] args) {
		Practice<Integer>p1=new Practice<Integer>();
		p1.add(10, 20);
		Practice<String>p2=new Practice<String>();
		p2.add("Hello","Bye");
		
		Practice<Float>p3=new Practice<Float>();
		p3.add(10.1F, 20.1F);
		
		List<String>list=new ArrayList<String>();
		list.add("coforge");
		p3.sub(list);
	}

}
