package Screenshot;

import java.awt.AWTException;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class MultipleScreenshot  {

	public static void main(String[] args) throws AWTException {
		WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://WWW.instagram.com");
		 
		 Date currentDate = new Date();
		 System.out.println(currentDate);
		 String date = currentDate.toString().replaceAll(" ", "_").replace(":", "_");
		 File screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		
		 File destination = new File(".\\Screenshot\\"+ date +".png");
		 try {
			FileHandler.copy(screenshot, destination);
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		 System.out.println(date);
		
		 
		 
	}

	
}
