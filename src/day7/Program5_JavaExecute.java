package day7;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program5_JavaExecute {
	public static void main(String[] args) throws InterruptedException{
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		JavascriptExecutor js=driver;
		js.executeScript("document.getElementById('name').value='hello'");
		Thread.sleep(3000);
		js.executeScript("window.scrollBy(0,800)");
		
	}
}
//amazon.in->television->amazon choice ka xpath