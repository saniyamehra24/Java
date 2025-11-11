package selenium_Day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program7_GetMethod {
	public static void main(String[] args) throws InterruptedException{
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		System.out.println(driver.getTitle());

		
		WebElement startBtn=driver.findElement(By.name("start"));
		System.out.println(startBtn.getAttribute("Onclick"));
		System.out.println(startBtn.getCssValue("font-size"));
		System.out.println(startBtn.getTagName());
		System.out.println(startBtn.getText());
		System.out.println(startBtn.isDisplayed());
		System.out.println(startBtn.isEnabled());
		System.out.println(startBtn.isSelected());
		System.out.println(startBtn.getLocation().getX());
		System.out.println(startBtn.getRect().getWidth());

	}

}
