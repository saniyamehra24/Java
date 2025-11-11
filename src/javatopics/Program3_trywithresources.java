package javatopics;

import java.io.File;
import java.io.FileWriter;

public class Program3_trywithresources {
	public static void main(String[] args) {
		File file=new File("C:\\Users\\Saniya.Mehra\\Downloads\\test1.txt");
		try(FileWriter fw=new FileWriter(file))
		{
			fw.write("\nthis is line five\nthis is line six");
			fw.close();
		}
		catch(Exception ex)
		{
			System.out.println(ex.getMessage());
		}
	}
}
