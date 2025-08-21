package frame;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingFrame {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		driver.get("https://wwW.letcode.in/frame");
		
		
		driver.switchTo().frame("firstFr"); //switchTo frame
		WebElement fname =driver.findElement(By.name("fname"));
		fname.sendKeys("kamalesh");
	
		
		WebElement innerFrame =driver.findElement(By.xpath("//iframe[@src='innerframe']"));
		driver.switchTo().frame(innerFrame); //switchTo innerFrame
		
		WebElement email =driver.findElement(By.name("email"));
		email.sendKeys("kamalesh@134gamil.com");
		
		
		driver.switchTo().parentFrame(); //again switchTo parentFrame
		WebElement lname =driver.findElement(By.name("lname"));
		lname.sendKeys("kamal");
	}

}
