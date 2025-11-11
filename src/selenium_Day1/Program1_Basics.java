package selenium_Day1;

import org.openqa.selenium.chrome.ChromeDriver;

public class Program1_Basics {
	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
	}
}
