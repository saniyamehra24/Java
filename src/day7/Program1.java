package day7;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;

//import javax.print.DocFlavor.URL;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program1 {
	public static void main(String[] args) throws InterruptedException, MalformedURLException, IOException{
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		driver.get("https://www.tutorialspoint.com/");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		List<WebElement>links=driver.findElements(By.xpath("//footer//a"));
		for(WebElement link:links)
		{
			System.out.println(link.getText());
			HttpURLConnection conn=(HttpURLConnection)
					new URL(link.getAttribute("href")).openConnection(); 
					conn.setRequestMethod("GET");
					conn.connect();
					if(conn.getResponseCode()==404)
					{
						System.out.println("Not Working");
					}
					else
						System.out.println("Working");

		}
	}
}
