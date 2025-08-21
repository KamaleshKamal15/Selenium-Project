package locatorsWebpage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathType {

	
	public static void amazonPage() {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://www.amazon.in");
		
		WebElement fashion =driver.findElement(By.xpath("//a[text()='Fashion']"));
		fashion.click();
		
		WebElement mensColthing =driver.findElement(By.xpath("(//img[@class='a-dynamic-image sl-sobe-carousel-sub-card-img'])[1]"));
		mensColthing.click();
		
		WebElement mensShorts = driver.findElement(By.xpath("//span[text()='Shorts']"));
		mensShorts.click();
		
		WebElement shortsPage =driver.findElement(By.xpath("(//img[@class='sp-dynamic-image'])[2]"));
		shortsPage.click();
		
		WebElement shortsBuy = driver.findElement(By.id("add-to-cart-button"));
		shortsBuy.click();
	
	}

	
	public static void main(String[] args) {
		amazonPage(); 
		
		
	}

}
