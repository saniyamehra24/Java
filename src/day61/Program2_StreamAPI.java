package day61;

import java.util.*;
import java.util.stream.*;

public class Program2_StreamAPI {
	public static void main(String[] args) {
		List<Integer>list=new ArrayList<Integer>();
		list.add(10);
		list.add(20);
		list.add(30);

		List<Integer>greaterList=list.stream().filter(num->(num>10)).collect(Collectors.toList());
		for(Integer num:greaterList)
			System.out.print(num+" ");
	}
}
