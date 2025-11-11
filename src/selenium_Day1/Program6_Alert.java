package selenium_Day1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program6_Alert {
	public static void main(String[] args) throws InterruptedException{
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.findElement(By.id("alertBtn")).click();
		Alert alertWin=driver.switchTo().alert();
		System.out.println(alertWin.getText());
		Thread.sleep(2000);
		alertWin.accept();
		
		driver.findElement(By.id("confirmBtn")).click();
		Alert ConfirmWin=driver.switchTo().alert();
		System.out.println(ConfirmWin.getText());
		Thread.sleep(2000);
		ConfirmWin.dismiss();
		
		driver.findElement(By.id("promptBtn")).click();
		Alert promptWin=driver.switchTo().alert();
		System.out.println(promptWin.getText());
		promptWin.sendKeys("coforge");
		promptWin.accept();
		Thread.sleep(2000);
	}
}
