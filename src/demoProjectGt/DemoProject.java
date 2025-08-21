package demoProjectGt;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DemoProject {
	
	static WebDriver driver;
	
	public static void regiter() {
	    driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
		driver.get("https://demowebshop.tricentis.com/");
	
		WebElement register =driver.findElement(By.xpath("//a[text()='Register']"));
		register.click();
		
		WebElement gender = driver.findElement(By.id("gender-male"));
		gender.click();
		
		WebElement firstName = driver.findElement(By.name("FirstName"));
		firstName.sendKeys("Kamalesh");
		
		WebElement lastName = driver.findElement(By.name("LastName"));
		lastName.sendKeys("M");
		
		WebElement email = driver.findElement(By.id("Email"));
		email.sendKeys("kamaleshmurugan15@gmail.com");
		
		WebElement password = driver.findElement(By.id("Password"));
		password.sendKeys("kamalesh@15");
		
		WebElement confirmPassword = driver.findElement(By.id("ConfirmPassword"));
		confirmPassword.sendKeys("kamalesh@15");
		
		WebElement finishRegiter = driver.findElement(By.id("register-button"));
		finishRegiter.click();
		
		WebElement continueRegiter = driver.findElement(By.xpath("//input[@class='button-1 register-continue-button']"));
		continueRegiter.click();

	}
	
	public static void login() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(300));
		driver.get("https://demowebshop.tricentis.com/");
		
		WebElement login = driver.findElement(By.xpath("//a[text()='Log in']"));
		login.click();
		
		WebElement email = driver.findElement(By.id("Email"));
		email.sendKeys("kamaleshmurugan15@gmail.com");
		
		WebElement pass = driver.findElement(By.id("Password"));
		pass.sendKeys("kamalesh@15");
		
		WebElement confirmLogin = driver.findElement(By.xpath("//input[@value='Log in']"));
		confirmLogin.click();
	}
	
	public static void address() {
		   WebElement companyName = driver.findElement(By.id("BillingNewAddress_Company"));
			companyName.sendKeys("Greens Technology");
			
			WebElement country =driver.findElement(By.id("BillingNewAddress_CountryId"));
			Select select = new Select(country);
			select.selectByVisibleText("India");
			
			
			
			WebElement city = driver.findElement(By.name("BillingNewAddress.City"));
			city.sendKeys("Tiruttani");
			
			WebElement address1 =driver.findElement(By.xpath("(//input[@class='text-box single-line'])[5]"));
			address1.sendKeys("Tiruttani, TamilNadu");
			
			WebElement address2 = driver.findElement(By.name("BillingNewAddress.Address2"));
			address2.sendKeys("Tiruttani, TamilNadu");
			
			WebElement zipPostalCode = driver.findElement(By.name("BillingNewAddress.ZipPostalCode"));
			zipPostalCode.sendKeys("17983@9");
			
	     	WebElement phoneNumber = driver.findElement(By.name("BillingNewAddress.PhoneNumber"));
			phoneNumber.sendKeys("9267547379");
			
			WebElement faxNumber = driver.findElement(By.name("BillingNewAddress.FaxNumber"));
			faxNumber.sendKeys("123456567098");
			
			WebElement continues =driver.findElement(By.xpath("(//input[@type='button'])[2]"));
			continues.click();

	}

	public static void demoProject()  {
		
		
		WebElement computers =driver.findElement(By.xpath("(//a[@href='/computers'])[3]"));
		computers.click();
		
		WebElement noteBook =driver.findElement(By.xpath("//img[@title='Show products in category Notebooks']"));
		noteBook.click();
		
		WebElement shoppingCart = driver.findElement(By.xpath("(//a[@class='ico-cart'])[1]"));
		shoppingCart.click();
		
		WebElement countryName = driver.findElement(By.id("CountryId"));
		Select sel = new Select(countryName);
		sel.selectByVisibleText("India");
		
		WebElement stateName = driver.findElement(By.id("StateProvinceId"));
		Select sel1 = new Select(stateName);
		sel1.selectByValue("0");
		
		WebElement zipCode = driver.findElement(By.name("ZipPostalCode"));
		zipCode.sendKeys("17983@9");
		
		WebElement estimateShipping = driver.findElement(By.name("estimateshipping"));
		estimateShipping.click();
		
		WebElement termsAndCondition = driver.findElement(By.id("termsofservice"));
		termsAndCondition.click();
		
		WebElement checkout = driver.findElement(By.id("checkout"));
		checkout.click();
		
		WebElement continues1 = driver.findElement(By.xpath("(//input[@class='button-1 new-address-next-step-button'])[1]"));
		continues1.click();
		
		WebElement continues2 = driver.findElement(By.xpath("(//input[@type='button'])[3]"));
		continues2.click();
		
		WebElement airShipping =driver.findElement(By.xpath("//label[text()='Next Day Air (0.00)']"));
		airShipping.click();
		
		WebElement continues3 = driver.findElement(By.xpath("(//input[@type='button'])[4]"));
		continues3.click();
		
		WebElement paymentMethod  =driver.findElement(By.xpath("//label[text()='Purchase Order']"));
		paymentMethod.click();
		
		WebElement continues4 = driver.findElement(By.xpath("(//input[@type='button'])[5]"));
		continues4.click();
		
		WebElement purchaseOrderNumber = driver.findElement(By.id("PurchaseOrderNumber"));
		purchaseOrderNumber.sendKeys("98674568855");
		
		WebElement continues5 = driver.findElement(By.xpath("(//input[@type='button'])[6]"));
		continues5.click();
	
	}
	
	
	
	public static void main(String[] args)  {
		login();
		demoProject();

	}

}
