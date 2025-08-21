package alert;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingAlert {
	

	

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		driver.get("https://wwW.letcode.in/alert");
		
		
		
	   WebElement simpleAlert= driver.findElement(By.id("accept"));
	   simpleAlert.click();
	   Thread.sleep(3000);
	   driver.switchTo().alert().accept();
	   
	   WebElement confirmAlert= driver.findElement(By.id("confirm"));
	   confirmAlert.click();
	   Thread.sleep(3000);
	   driver.switchTo().alert().dismiss();
	   
	   
	   WebElement promptAlert= driver.findElement(By.id("prompt"));
	   promptAlert.click();
	   Thread.sleep(3000);
	   driver.switchTo().alert().sendKeys("kamal");
	   driver.switchTo().alert().accept();
	   

	}

}
