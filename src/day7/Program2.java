package day7;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Program2 {
	public static void main(String[] args) throws InterruptedException{
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		driver.get("file:///C:/Users/Saniya.Mehra/Downloads/html_pages/index.html");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		List<WebElement>rows=driver.findElements(By.xpath("//table//tr"));

		for(int i=2;i<=rows.size();i++)
		{
			int total=0;
			String food=driver.findElement(By.xpath("//table//tr[position()="+i+"]//td[1]")).getText();
			WebElement row=driver.findElement(By.xpath("//table//tr[position()="+i+"]//td[4]"));
			String stringTotal=row.getText();
			total=Integer.parseInt(stringTotal);
			System.out.println("total:"+total);
			row.findElement(By.tagName("a")).click();
			Thread.sleep(3000);
			
			List<WebElement>rows2=driver.findElements(By.xpath("//table//tr"));
			int sum2=0;
			
			for(int j=2;j<=rows2.size();j++)
			{
				String data=driver.findElement(By.xpath("(//table//tr)["+j+"]//td[3]")).getText();
				sum2=sum2+Integer.parseInt(data);

			}
			System.out.println("sum2:"+sum2);
			List<String> foodItems=new ArrayList();
			if(sum2!=total)
			{
				foodItems.add(food);
				driver.navigate().back();
			}
			
			System.out.println(foodItems);

		}
	}
}
