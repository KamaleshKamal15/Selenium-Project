package action_Robot_WindowsHandling;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;


public class SwitchOver {
	
	

	public static void main(String[] args) throws AWTException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://WWW.amazon.in");
		 
		 WebElement mobile = driver.findElement(By.xpath("(//a[@class='nav-a  '])[6]"));
		 Actions action = new Actions(driver);
		 action.contextClick(mobile).perform();
		 
		 Robot robot = new Robot();
		 Thread.sleep(2000);
		 robot.keyPress(KeyEvent.VK_DOWN);
		 Thread.sleep(2000);
		 robot.keyPress(KeyEvent.VK_ENTER);
		 
		 WebElement todaysDeals = driver.findElement(By.xpath("(//a[@class='nav-a  '])[5]"));
         action.contextClick(todaysDeals).perform();
         
         Robot robot1 = new Robot();
         Thread.sleep(2000);
		 robot1.keyPress(KeyEvent.VK_DOWN);
		 Thread.sleep(2000);
		 robot1.keyPress(KeyEvent.VK_ENTER);
		 
		 Thread.sleep(2000);
		 Set<String> allPageID = driver.getWindowHandles();
		 System.out.println(allPageID);
		 
		 for(String id:allPageID) {
			 Thread.sleep(2000);
			 String pageTitle =driver.switchTo().window(id).getTitle();
			 System.out.println(pageTitle);
			 
		 }
		 
		 
	}

}
