package SeleniumIntroduction;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Assignment7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,450)");
		WebElement tableData = driver.findElement(By.id("product"));
		System.out.println("Number of rows present in the product table incliuding header : "+ tableData.findElements(By.tagName("tr")).size());
		System.out.println("Number of columns present in the product table: " + tableData.findElements(By.tagName("th")).size());

		System.out.println(driver.findElements(By.tagName("tr")).get(2).getText());

	}

}
