package javaScriptExector;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class scrollDownAndUp {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		driver.get("https://wwW.amazon.in");
		
		JavascriptExecutor javascript = (JavascriptExecutor) driver;
		javascript.executeScript("window.scrollBy(0,1000)"); // scroll Down
		Thread.sleep(2000);
		javascript.executeScript("window.scrollBy(0,-500)"); // scroll up
		Thread.sleep(2000);
		javascript.executeScript("window.scrollTo(0,document.body.scrollHeight)"); // scroll page end
		
		WebElement careers =driver.findElement(By.xpath("//a[text()='Careers']"));
		javascript.executeScript("arguments[0].click();", careers); // element click
		
		
	}
}
