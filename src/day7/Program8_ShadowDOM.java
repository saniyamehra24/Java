package day7;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program8_ShadowDOM {
	public static void main(String[] args) throws Exception{
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		WebElement host = driver.findElement(By.xpath("//*[@id='shadow_host']"));
		SearchContext root=host.getShadowRoot();
		WebElement content = root.findElement(By.className("info"));
		System.out.println(content.getText());
	}		
}
