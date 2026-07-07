package day2;
//https://club.ministryoftesting.com/t/my-collection-of-dummy-sites-practical-testing-for-beginners/76939
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class Locators {

	public static void main(String[] args) {
		

        WebDriver driver = new ChromeDriver();   
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("logo")));

		driver.manage().window().maximize();
//		driver.get("https://ms.oodleslab.com/#/login");
//		driver.findElement(By.id("username")).sendKeys("maneesh@oodles.io");
//		driver.findElement(By.id("password")).sendKeys("Oodles@Stage");
//		driver.findElement(By.cssSelector(".login-btn")).click();	 // using css selector
//		driver.findElement(By.linkText("People")).click();
//		List <WebElement> spanTags = driver.findElements(By.tagName("a"));
//		System.out.println(spanTags.size());
//		for (int i = 0; i < spanTags.size(); i++) {
//		    System.out.println(spanTags.get(i));
//		}
//	
	
		driver.get("https://demoqa.com/forms");
		
//	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//
//        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("logo")));
//		
//		
//		boolean isLogoDisplayed = driver.findElement(By.id("logo")).isDisplayed();
//		System.out.println(isLogoDisplayed);
//		driver.findElement(By.linkText("Tablets")).click();
//		List <WebElement> headerlinks = driver.findElements(By.className("list-inline-items"));
//		System.out.println(headerlinks.size());
		
		driver.findElement(By.id("item-0")).click();
;
	}

}
