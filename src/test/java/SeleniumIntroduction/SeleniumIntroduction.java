/**
 * 
 */
package SeleniumIntroduction;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * 
 */
public class SeleniumIntroduction {

	/**
	 * @param args
	 */
	public static void main(String[] args) throws InterruptedException {

		// implicit wait - 5 Seconds time out

		// Invoking Browser
		// ChromDriver --> Methods
		// ChromeDriver.exe --> Chrome browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		System.out.println(driver.getTitle());
		System.out.println(driver.getCurrentUrl());
		driver.findElement(By.id("inputUsername")).sendKeys("piyushdalmia");
		driver.findElement(By.name("inputPassword")).sendKeys("piyushdalmia");
		driver.findElement(By.className("signInBtn")).click();
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText());
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Piyush Dalmia");
		driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("piyusdalmia9900@gmail.com");
		// driver.findElement(By.xpath("//input[@placeholder='Phone
		// Number']")).sendKeys("1234567890");

		// I write the same line of code for the phone number field using xpath
		// attribute using index value
		// driver.findElement(By.xpath("//input[@type='text'][3]")).sendKeys("1234567890");

		// I write the same code using parent to child element as if there is no
		// attributes in the tags we can use this approach
		driver.findElement(By.xpath("//form/input[3]")).sendKeys("1234567890");

		// input[@type='text'][3]
		driver.findElement(By.className("reset-pwd-btn")).click();
		System.out.println(driver.findElement(By.cssSelector("form p")).getText());

		driver.findElement(By.className("go-to-login-btn")).click();

		Thread.sleep(1000);
		driver.findElement(By.cssSelector("#inputUsername")).sendKeys("piyushdalmia");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("rahulshettyacademy");
		driver.findElement(By.id("chkboxOne")).click();
		driver.findElement(By.id("chkboxTwo")).click();
		driver.findElement(By.xpath("//button[@type='submit']")).click();

		// driver.close(); // it closes the current window where selenium is current
		// focuses on
		// driver.quit(); // It closes all the windows which is opened by the selenium
		// during performing any operation

	}

}
