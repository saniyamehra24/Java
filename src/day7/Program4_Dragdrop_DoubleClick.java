package day7;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Program4_Dragdrop_DoubleClick {
	public static void main(String[] args) throws InterruptedException{
		ChromeDriver driver = new ChromeDriver();
		Thread.sleep(3000);
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		Thread.sleep(3000);
		
		/*Actions act =new Actions(driver);
		WebElement drag=driver.findElement(By.id("draggable"));
		WebElement drop=driver.findElement(By.id("droppable"));

		act.dragAndDrop(drag,drop).build().perform();
		WebElement dblClick=driver.findElement(By.xpath("//*[@ondblClick]"));

		Thread.sleep(3000);
		
		act.doubleClick(dblClick).build().perform();	*/
		
		//Keyup
		
		WebElement name=driver.findElement(By.id("name"));
		Thread.sleep(3000);
		Actions act =new Actions(driver);
		act.keyDown(Keys.SHIFT).build().perform();
		name.sendKeys("hello");

		act.keyUp(Keys.SHIFT).build().perform();
		name.sendKeys("bye");
	}
}
