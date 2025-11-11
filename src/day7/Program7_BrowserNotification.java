package day7;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Program7_BrowserNotification {
	public static void main(String[] args) throws InterruptedException {
		Map<String,Object>prefs = new HashMap<String,Object>();
		prefs.put("profile.default_content_setting_values.notifications", 1);
		ChromeOptions options=new ChromeOptions();
		options.setExperimentalOption("prefs", prefs);
		ChromeDriver driver=new ChromeDriver(options);
		driver.get("https://www.spicejet.com/");
		driver.manage().window().maximize();
		Thread.sleep(3000);
	}
}
