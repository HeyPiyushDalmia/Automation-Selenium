package SeleniumIntroduction;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WaitTopic {
	
	public static void addItems(WebDriver driver, String[] itemNeeded)
	{
		List<WebElement> productList = driver.findElements(By.cssSelector("h4.product-name"));
		int j = 0;
		for (int i = 0; i < productList.size(); i++) {
			String product = productList.get(i).getText();
			String productName[] = product.split("-");
			String name = productName[0].trim();

			// convert the array to the ArrayList and Then compare the product name with the
			// ItemNeedList
			List itemNeededList = Arrays.asList(itemNeeded);

			if (itemNeededList.contains(name)) {
				/*
				 * We use this line of cADD TO CARTode Thread.sleep because when we click on the add to
				 * cart button then this text changes dynamically so we use the text() function
				 * to identify the add to cart button using index and there index value changes
				 */
//				Thread.sleep(5000);
				driver.findElements(By.xpath("//div[@class='product-action']")).get(i).click();
			}
			if (j == itemNeeded.length) {
				break;
			}

		}

	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
		String[] itemNeeded = { "Cauliflower", "Potato" };
		addItems(driver, itemNeeded);

	}

}
