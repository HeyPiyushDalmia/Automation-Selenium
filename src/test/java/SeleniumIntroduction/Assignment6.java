package SeleniumIntroduction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.findElement(By.xpath("//input[@value='option2']")).click();
		String name = driver.findElement(By.xpath("//input[@value='option2']")).getAttribute("value");		WebElement optionDropdown = driver.findElement(By.id("dropdown-class-example"));
		Select options = new Select(optionDropdown);
		options.selectByValue(name);
		driver.findElement(By.id("name")).sendKeys(name);
		driver.findElement(By.id("alertbtn")).click();
		String alertText = driver.switchTo().alert().getText();
		if (alertText.contains(name))
		{
			System.out.print(name + " is present in the alert box");
		}

	}

}
