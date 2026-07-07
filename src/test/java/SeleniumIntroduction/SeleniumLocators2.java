package SeleniumIntroduction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class SeleniumLocators2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		driver.get("https://rahulshettyacademy.com/locatorspractice/");

		String password = getPassword(driver);

		Thread.sleep(1000);
		driver.findElement(By.cssSelector("#inputUsername")).sendKeys("piyushdalmia");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys(password);
		driver.findElement(By.id("chkboxOne")).click();
		driver.findElement(By.id("chkboxTwo")).click();
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(1000);
		String isLoggedIn = driver.findElement(By.xpath("//div/p")).getText();
		Assert.assertEquals(driver.findElement(By.xpath("//div/p")).getText(), "You are successfully logged in.");
		if (isLoggedIn.equals("You are successfully logged in.")) {
			System.out.println("We have successfully loged in and we get this message on the screen: " + isLoggedIn);

			// different ways to click an element using xpath and css selector and classname
			// driver.findElement(By.xpath("//button[@class='logout-btn']")).click();
			// //working
			// driver.findElement(By.xpath("//div/button")).click(); //working
			// driver.findElement(By.cssSelector("button[class='logout-btn']")).click(); //
			// working
			driver.findElement(By.className("logout-btn")).click();
			System.out.println("Logout button has been clicked");
		} else {
			System.out.println("There is some issue in the if block. Try again");
		}

	}

	public static String getPassword(WebDriver driver) throws InterruptedException {
		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Piyush Dalmia");
		driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("piyusdalmia9900@gmail.com");
		driver.findElement(By.xpath("//input[@placeholder='Phone Number']")).sendKeys("1234567890");
		driver.findElement(By.className("reset-pwd-btn")).click();
		String passwordText = driver.findElement(By.cssSelector("form p")).getText();
		String[] PasswordArray = passwordText.split("'");
		String password = PasswordArray[1].split("'")[0];
		driver.findElement(By.className("go-to-login-btn")).click();
		return password;
	}

}
