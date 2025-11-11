package selenium_Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program9_Frame {
	public static void main(String[] args) throws InterruptedException{
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		driver.get("https://leafground.com/frame.xhtml");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		WebElement frametag=driver.findElements(By.tagName("iframe")).get(2);
		driver.switchTo().frame(frametag);
		WebElement nestedFrame=driver.findElement(By.tagName("iFrame"));
		driver.switchTo().frame(nestedFrame);
		driver.findElement(By.id("Click")).click();
		driver.switchTo().defaultContent();
		driver.findElements(By.tagName("input")).get(20).sendKeys("hello");

	}
}
