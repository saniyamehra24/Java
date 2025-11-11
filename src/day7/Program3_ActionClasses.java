package day7;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Program3_ActionClasses {
	public static void main(String[] args) throws InterruptedException{
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		Actions act =new Actions(driver);
		WebElement hover=driver.findElement(By.xpath("//*[@class='dropbtn']"));
		act.scrollToElement(hover).build().perform();
		Thread.sleep(3000);
		act.scrollByAmount(0,100).build().perform();
		Thread.sleep(3000);
		act.moveToElement(hover).build().perform();
		Thread.sleep(3000);
		
	}
}
