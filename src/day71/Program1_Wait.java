package day71;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Program1_Wait {
	public static void main(String[] args) throws InterruptedException{
		ChromeDriver driver = new ChromeDriver();
		//driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		Thread.sleep(3000);
		driver.get("https://www.geeksforgeeks.org/");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		/*
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebElement btn=driver.findElement(By.className("signinButton"));
		btn.click();
		*/
		/*
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable((By.className("signinButton"))));
		driver.findElement(By.className("signinButton")).click();
		*/
	}
}
