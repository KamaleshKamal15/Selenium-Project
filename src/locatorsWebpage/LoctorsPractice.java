package locatorsWebpage;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.TakesScreenshot;

public class LoctorsPractice {

	public static void instagramPage() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://WWW.instagram.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		
		WebElement element =driver.findElement(By.name("username"));
		element.sendKeys("kamalakamal");
		
		WebElement username =driver.findElement(By.name("password"));
		username.sendKeys("kamal@123");
		
		WebElement userlogin =driver.findElement(By.xpath("//button[@class=' _acan _acap _acas _aj1- _ap30']"));
		userlogin.click();
		
	}
	
	public static void screenshotPage() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://WWW.facebook.com");
		TakesScreenshot screenshot = (TakesScreenshot)driver;
		File source =screenshot.getScreenshotAs(OutputType.FILE);
		File destination = new File("C:\\Users\\kammi\\eclipse-workspace\\SeleniumProject\\screenshot\\SS.png");
		try {
		FileHandler.copy(source, destination);
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	
	

	
	
	public static void main(String[] args) {
		screenshotPage();
	}

}
