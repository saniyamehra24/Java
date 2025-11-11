package javatopics;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Program8_ReadFile {
	public static void main(String[] args) throws IOException {
		File file=new File("C:\\Users\\Saniya.Mehra\\Downloads\\test1.txt");
		FileReader fr=new FileReader(file);
		BufferedReader br=new BufferedReader(fr);
		String st;
		while((st=br.readLine())!=null)
		{
			System.out.println(st);
		}
	}
}
