package testcases;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class ReadFile {
	public static void main(String[] args) throws Exception {
		Properties prop = new Properties();
		FileInputStream fls = new FileInputStream("C:\\Users\\Saniya.Mehra\\eclipse-workspace\\Coforge_Testing\\src\\testcases\\data.properties");
		prop.load(fls);
		System.out.println(prop.getProperty("url"));
		fls.close();
	}
}
