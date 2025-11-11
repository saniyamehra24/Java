package selenium_Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Program4 {
	public static void main(String[] args) throws InterruptedException{
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		driver.findElement(By.id("singleFileInput"))
		.sendKeys("Downloads\\Coforge.txt");
		Thread.sleep(3000);

		
		/*WebElement nameBox=driver.findElement(By.id("name"));
		nameBox.sendKeys("coforge");
		Thread.sleep(3000);
		driver.findElement(By.id("female")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("saturday")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("sunday")).click();
		Thread.sleep(3000);
		
		WebElement country=driver.findElement(By.id("country"));
		Select selectCountry=new Select(country);
		selectCountry.selectByIndex(3);
		Thread.sleep(3000);
		selectCountry.selectByValue("australia");
		Thread.sleep(3000);
		selectCountry.selectByVisibleText("Japan");*/
	}
}
