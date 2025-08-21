package locatorsWebpage;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class LocatorsWebpage {

	public static void facebookPage() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://WWW.facebook.com");
		
		WebElement id =driver.findElement(By.id("email"));
		id.sendKeys("Kamalesh");
		
		WebElement userid = driver.findElement(By.id("pass"));
		userid.sendKeys("kamal#$@17");
		
		WebElement username = driver.findElement(By.name("login"));
		username.click();
		
	 
	}
	
	public static void instagramPage() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://WWW.instagram.com");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		
		WebElement element = driver.findElement(By.name("username"));
		element.sendKeys("Kamalesh");
		
		WebElement username = driver.findElement(By.name("password"));
		username.sendKeys("ka@#kkjb");

		WebElement xpath = driver.findElement(By.xpath("//button[@class=' _acan _acap _acas _aj1- _ap30']"));
		xpath.click();
		
		

	}
	
	
	public static void main(String[] args) {
		instagramPage(); 
	}

}
