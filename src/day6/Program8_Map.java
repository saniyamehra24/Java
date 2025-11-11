//the day today is very very cold
//the=1
//day=1
//very=2	(Occurrence of words)

package day6;
import java.util.*;
import java.util.Map.*;
public class Program8_Map {
	public static void main(String[] args) {
		String str = "the day today is very very cold";
		HashMap<String,Integer>map = new HashMap<String,Integer>();
		String []words=str.split(" ");
		for(String word : words)
		{
			if(map.containsKey(word))
			{
				int value=map.get(word);
				map.put(word, ++value);
			}
			else
				map.put(word, 1);
		}
		System.out.println();	
	}

}
