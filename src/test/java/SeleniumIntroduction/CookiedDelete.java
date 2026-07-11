package SeleniumIntroduction;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CookiedDelete {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();  // to delete all the cookies
	//	driver.manage().deleteCookieNamed("SessionKey");  // Used to delete specific cookie
		driver.get("https://www.google.com");
	}

}
