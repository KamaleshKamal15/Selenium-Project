package locatorsWebpage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicXpath {

	public static void main(String[] args) {
		 WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://www.myntra.com/women-jeans");
		 
		 List<WebElement> offers = driver.findElements(By.xpath("//span[@class='product-strike']//following::span[@class='product-discountPercentage']"));
		 
		 List<String> allOffers = new ArrayList<>();
		 
		 for(int i=0; i<offers.size(); i++) {
			 String off = offers.get(i).getText();
			 allOffers.add(off);
		 }
		 
		 
		 System.out.println(allOffers);
		 
		 String maximumOffer = Collections.max(allOffers);
		 
		 System.out.println("maximumOffer: "+maximumOffer);
		 
		 System.out.println("Minimumoffer: "+Collections.min(allOffers));
	}
}