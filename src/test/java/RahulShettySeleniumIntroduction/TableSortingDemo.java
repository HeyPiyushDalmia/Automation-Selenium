package RahulShettySeleniumIntroduction;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class TableSortingDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
		driver.get("https://rahulshettyacademy.com/seleniumPractise/#/offers");
		//click on the column
		// capture the webelements in a list
		// capture the text from the web element and store them in the list
		// sort the list
		driver.findElement(By.xpath("//th[1]")).click();
		List<WebElement> names1 = driver.findElements(By.xpath("//tr/td[1]"));
		List<String> originalList = names1.stream().map(s->s.getText()).collect(Collectors.toList());
		
		List<String> sortedList = originalList.stream().sorted().collect(Collectors.toList());
		
		Assert.assertEquals(originalList, sortedList);
		
	
		List<String> price = names1.stream().filter(s->s.getText().contains("Beans")).map(s->getPriceofVegetable(s)).collect(Collectors.toList());
		price.forEach(a->System.out.println(a));
		
	}

	public static String getPriceofVegetable(WebElement s) {
		// TODO Auto-generated method stub
		String pricevalue = s.findElement(By.xpath("following-sibling::td[1]")).getText();
		return pricevalue;
	}

}
