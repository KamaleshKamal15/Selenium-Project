package Browser;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NewSelenium {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://WWW.instagram.com");
		String pageUrl =driver.getCurrentUrl();
		System.out.println(pageUrl);
		String pageTitle = driver.getTitle();
		System.out.println(pageTitle);
		driver.navigate().to("https://WWW.facebook.com");
		String pageTitle2 =driver.getTitle();
		System.out.println(pageTitle2);
		driver.navigate().to("https://WWW.whatsapp.com");
		driver.navigate().back();
		driver.navigate().refresh();
		String pageTitle1 =driver.getTitle();
		System.out.println(pageTitle1);
		driver.close();
	}

}
