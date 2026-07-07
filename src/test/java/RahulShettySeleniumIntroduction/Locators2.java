package RahulShettySeleniumIntroduction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Locators2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		driver.get("https://rahulshettyacademy.com/locatorspractice/");
		String name = "piyushdalmia";
		driver.findElement(By.cssSelector("#inputUsername")).sendKeys(name);
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("rahulshettyacademy");
		driver.findElement(By.id("chkboxOne")).click();
		driver.findElement(By.id("chkboxTwo")).click();
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(1000);
		String isLoggedIn = driver.findElement(By.xpath("//div/p")).getText();
		Assert.assertEquals(driver.findElement(By.xpath("//div/p")).getText(),"You are successfully logged in.");
		if (isLoggedIn.equals("You are successfully logged in."))
		{
			System.out.println("We have successfully loged in and we get this message on the screen: "+isLoggedIn);
			Assert.assertEquals(driver.findElement(By.cssSelector("div[class='login-container'] h2")).getText(),"Hello "+name+",");
			// different ways to click an element using xpath and css selector and classname
			//driver.findElement(By.xpath("//button[@class='logout-btn']")).click();                 //working	
			//driver.findElement(By.xpath("//div/button")).click();									//working
			//driver.findElement(By.cssSelector("button[class='logout-btn']")).click();             // working
			driver.findElement(By.className("logout-btn")).click();
			System.out.println("Logout button has been clicked");
		}
		else
		{
			System.out.println("There is some issue in the if block. Try again");
		}
	}

}
