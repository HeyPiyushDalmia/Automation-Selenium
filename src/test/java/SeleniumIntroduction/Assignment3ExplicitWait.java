package SeleniumIntroduction;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Assignment3ExplicitWait {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--guest");
//		Map<String, Object> prefs = new HashMap<>();
//		prefs.put("credentials_enable_service", false);
//		prefs.put("profile.password_manager_enabled", false);
//		
//		options.setExperimentalOption("prefs", prefs);

		WebDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		driver.get("https://rahulshettyacademy.com/loginpagePractise/");
		String text = driver.findElement(By.xpath("//p[@class='text-center text-white']")).getText();
		String[] name = text.split("and");
		String[] username = name[0].split("is");
		String user = username[1].trim();
		driver.findElement(By.id("username")).sendKeys(user);
		String[] initialPassword = text.split("Password is ");
		String pass = initialPassword[1].split("\\)")[0];
		System.out.println(pass);
		driver.findElement(By.id("password")).sendKeys(pass);
		driver.findElement(By.xpath("//label[2]//span[2]")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("okayBtn")));
		driver.findElement(By.id("okayBtn")).click();
		driver.findElement(By.id("signInBtn")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".card")));
		List<WebElement> productList = driver.findElements(By.className("card-title"));
		for (int i = 1; i <= productList.size(); i++) {
			driver.findElement(By.xpath("//body//app-root//app-card[" + i + "]//button")).click();
		}
		driver.findElement(By.xpath("//li[@class='nav-item active']")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button[class='btn btn-success']")));
		driver.findElement(By.cssSelector("button[class='btn btn-success']")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("country")));
		driver.findElement(By.id("country")).click();
		driver.findElement(By.id("country")).sendKeys("Ind");
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".suggestions ul li a")));
		List<WebElement> country = driver.findElements(By.cssSelector(".suggestions ul li a"));
		for (WebElement option : country) {
			System.out.print("Inside for loop");
			if (option.getText().equalsIgnoreCase("India")) {
				option.click();
				break;
			}
		}
		driver.findElement(By.xpath("//input[@id='checkbox2']")).click();
		driver.findElement(By.xpath("//input[@value='Purchase']")).click();
		String successText = driver.findElement(By.xpath("//div[@class='alert alert-success alert-dismissible']"))
				.getText();
		System.out.println(successText);

	}

}
