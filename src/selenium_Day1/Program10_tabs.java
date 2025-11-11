package selenium_Day1;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program10_tabs {
	//*[@id="HTML4"]/div[1]/button
	public static void main(String[] args) throws InterruptedException{
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		driver.findElement(By.xpath("	//*[@id=\"HTML4\"]/div[1]/button\r\n")).click();
		Thread.sleep(3000);
		Set<String>windows=driver.getWindowHandles();
		Iterator<String>it=windows.iterator();
		String parent=it.next();
		String child=it.next();
		driver.switchTo().window(parent);
		Thread.sleep(3000);
		driver.switchTo().window(child);
		Thread.sleep(3000);
		driver.close();
		Thread.sleep(3000);
		driver.switchTo().window(parent);
		Thread.sleep(3000);
		driver.close();

		//*[@id="name"]
		
	}
}
