//maven repository->commonio->2.20->files->download jarfile

package day7;

import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program6_ScreenshotSelenium {
	public static void main(String[] args) throws InterruptedException, IOException{
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		File src =driver.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(src,new File("./image1.JPG"));
	}

}


