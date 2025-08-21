package ipt;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathPractice {
	
	static WebElement driver;
	static Integer min;
	static List<Integer> list = new ArrayList<>();
	
	public static void dynamicXpath() {
		WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.get("https://www.myntra.com/men-sports-shoes");

		 List<WebElement> allPrice =driver.findElements(By.xpath("//span[@class='product-strike']//preceding-sibling::span[@class='product-discountedPrice'"));
		 
		 for(WebElement price:allPrice) {
			 String getPrice = price.getText();
			 System.out.println(getPrice);
			 String replaceAll = getPrice.replaceAll("Rs.", "");
			 int parsenInt = Integer.parseInt(replaceAll);
			list.add(parsenInt);
		   
			 
		 }
		 System.out.println(list);
		 
		

	}
	
	
	
	
	
	
	
	
	
	
	
	
    public static void main(String[] args) {
    	dynamicXpath();
}
}
