package selenium_Day1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program5_FileUpload {
	public static void main(String[] args) throws InterruptedException{
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		List<WebElement>inputList=driver.findElements(By.tagName("input"));
		for(WebElement input:inputList)
		{
			input.sendKeys("hello");
		}
		Thread.sleep(3000);
	}
}
