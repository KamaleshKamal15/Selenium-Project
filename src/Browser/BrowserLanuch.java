package Browser;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrowserLanuch {
	
	
	public void webdriverMethod() {
		WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://WWW.instagram.com");
		 String pageTitle = driver.getTitle();
		 System.out.println(pageTitle);
		 String pageUrl = driver.getCurrentUrl();
		 System.out.println(pageUrl);

		 driver.get("https://WWW.facebook.com");
		 driver.navigate().back();
		
		 String handle =driver.getWindowHandle();
		 System.out.println(handle);
		 
		 Set handles= driver.getWindowHandles();
		 System.out.println(handles);
		
		 //driver.close();
	}
	
	public void navigationMethod() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://WWW.youtube.com");
		driver.navigate().to("https://WWW.facebook.com");
		String pageTitle =driver.getTitle();
		System.out.println(pageTitle);
		driver.navigate().back();
		String pageTitle1 = driver.getTitle();
		System.out.println(pageTitle1);
		driver.navigate().forward();
		driver.navigate().refresh();
		String pageTitle2 = driver.getTitle();
		System.out.println(pageTitle2);
		driver.close();
	}
	
	

	public static void main(String[] args) {
		BrowserLanuch browser = new  BrowserLanuch();
		browser.webdriverMethod();
	}
}
 