package action_Robot_WindowsHandling;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseandKeyboard {
	
	public static void MouseandKey() throws AWTException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://WWW.amazon.in");

		 WebElement home =driver.findElement(By.xpath("//a[text()='Home & Kitchen']"));
		
		 Actions action = new Actions(driver);
		 action.contextClick(home).perform();
		 
		 Robot robot = new Robot();
		 robot.keyPress(KeyEvent.VK_DOWN);
		 Thread.sleep(3000);
		 robot.keyPress(KeyEvent.VK_DOWN);
		 Thread.sleep(3000);
		 robot.keyPress(KeyEvent.VK_UP);
		 Thread.sleep(3000);
		 robot.keyPress(KeyEvent.VK_ENTER);

	}
	
	public static void amazonLang() {
		WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://WWW.amazon.in");
		 
		 WebElement account_List =driver.findElement(By.xpath("//span[@class='nav-line-2 ']"));
		 Actions action = new Actions(driver);
		 action.moveToElement(account_List).perform();
		 
		 WebElement yourAccount =driver.findElement(By.xpath("//span[text()='Your Account']"));
		 yourAccount.click();

	}
	
	private static void practice() {
		WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://WWW.amazon.in");
		 
		 WebElement bestSeller =driver.findElement(By.xpath("(//a[@class='nav-a  '])[4]"));
		 
		 Actions action = new Actions(driver);
		 action.clickAndHold(bestSeller).perform();
		 try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
		
			e.printStackTrace();
		}
		 action.release(bestSeller).perform();

	}
	

	public static void main(String[] args) throws AWTException, InterruptedException {
		practice();
	
	
	}

}
