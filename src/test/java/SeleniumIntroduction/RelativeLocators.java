package SeleniumIntroduction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.*;

public class RelativeLocators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
		driver.get("https://rahulshettyacademy.com/angularpractice/");
		WebElement nameEditBox = driver.findElement(By.cssSelector("[name='name'"));
		System.out.println(driver.findElement(with(By.tagName("label")).above(nameEditBox)).getText());
		WebElement checkBox = driver.findElement(By.cssSelector("[for='exampleCheck1'"));
		driver.findElement(with(By.tagName("input")).toLeftOf(checkBox)).click();
		WebElement employmentStatus = driver.findElement(By.cssSelector("[for='exampleFormControlRadio1'"));
		driver.findElement(with(By.tagName("div")).toRightOf(employmentStatus)).click();
		WebElement dateofbirth = driver.findElement(By.cssSelector("[for='dateofBirth'"));
		driver.findElement(with(By.tagName("input")).below(dateofbirth)).click();
		
		
	}

}
