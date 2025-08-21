package dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownTypes {
	static WebDriver driver;
	
	public static void browerLunch() {
	    driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://letcode.in/dropdowns");
		
	}
	
	public static void fruits_Superheros() {
		
        WebElement fruits= driver.findElement(By.id("fruits"));
		Select select = new Select(fruits);
		select.selectByIndex(1);
		
		WebElement superheros = driver.findElement(By.id("superheros"));
		Select sel = new Select(superheros);
		sel.selectByValue("bt");
		sel.selectByVisibleText("The Avengers");
	}
	
	 public static void country_Lang() {
		 WebElement language =driver.findElement(By.id("lang"));
			Select sel1 = new Select(language);
			sel1.selectByValue("sharp");
			
			 List <WebElement> allOption = sel1.getOptions();
		       for(WebElement option : allOption) {
		    	   System.out.println(option.getText());
		       }	
		
			WebElement country = driver.findElement(By.id("country"));
			Select sel2 = new Select(country);
			sel2.selectByValue("India");
			
			List <WebElement> selectedOption = sel2.getAllSelectedOptions();	
			for(WebElement Option1 : selectedOption) {
				System.out.println(Option1.getText());
			}
			
			WebElement element = driver.findElement(By.id("lang"));
			Select sel3 = new 	Select(element);
			if(sel3.isMultiple()) {
				System.out.println("DropDown is Multiple selection");
			} else {
				System.out.println("DropDowm is single selection");
			}
			
}
	
	public static void main(String[] args) {
		browerLunch();
		fruits_Superheros();
		country_Lang();
		
		}
		
	}

