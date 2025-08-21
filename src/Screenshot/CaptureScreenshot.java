package Screenshot;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class CaptureScreenshot {
   static WebDriver driver;
	
	public static void lunchBrowser() {
		 driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://instagram.com");
		 driver.navigate().to("https://www.flipkart.com");
	
	}
	
	public static void pagescreenshot() {
		TakesScreenshot screenshot = (TakesScreenshot)driver;
		File source = screenshot.getScreenshotAs(OutputType.FILE);
		File destination = new File("C:\\Users\\kammi\\eclipse-workspace\\SeleniumProject\\screenshot\\Kamalesh.png");
		try {
			FileHandler.copy(source, destination);
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		driver.close();
	}
	
	
	
	public static void main(String[] args) {
		lunchBrowser();
		pagescreenshot();

	}

}
