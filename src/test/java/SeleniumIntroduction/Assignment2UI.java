package SeleniumIntroduction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment2UI {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		driver.findElement(By.cssSelector("div[class='form-group'] input[name='name']")).sendKeys("Piyush Dalmia");
		driver.findElement(By.cssSelector("div[class='form-group'] input[name='email']")).sendKeys("piyushdalmia9900@gmail.com");
		driver.findElement(By.xpath("//div[@class='form-group']/input[@placeholder='Password']")).sendKeys("piyush@123");
		driver.findElement(By.id("exampleCheck1")).click();
		driver.findElement(By.id("inlineRadio1")).click();
		driver.findElement(By.xpath("//div[@class='form-group']/input[@type='date']")).sendKeys("16/03/2001");
		driver.findElement(By.xpath("//input[@type='submit']")).click();
		System.out.print(driver.findElement(By.xpath("//a[@class='close']")).getText());

	}

}
