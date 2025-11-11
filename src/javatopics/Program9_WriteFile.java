package javatopics;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Program9_WriteFile {
	public static void main(String[] args) throws IOException {
		File file=new File("C:\\Users\\Saniya.Mehra\\Downloads\\test1.txt");
		FileWriter fw=new FileWriter(file,true);  //		FileWriter fw=new FileWriter(file);  it will overwrite not append

		fw.write("\nthis is new line");
		fw.close();
	}
}
