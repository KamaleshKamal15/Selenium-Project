package Browser;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Web_Element {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://WWW.amazon.in");
		
		WebElement boat =driver.findElement(By.xpath("//img[@alt='boAt']"));
		boat.click();
		
		List<WebElement> element = driver.findElements(By.xpath("//span[@class='a-price-whole']"));
		
		
		for(WebElement price:element) {
			System.out.println(price.getText());
		}
		
	}

}
