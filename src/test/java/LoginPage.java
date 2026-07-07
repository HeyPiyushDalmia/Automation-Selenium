import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPage {
public static void main ( String[] args)
{
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(100));
	driver.get("https://dev-server-mp3-os-4e1ee273b865.herokuapp.com/admin/login?redirect=/content/solutions");
	driver.findElement(By.xpath("//input[@type='email']")).sendKeys("mohit.virmani@oodles.io");
	driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Azer#123");
	driver.findElement(By.xpath("//button[@type='submit']")).click();
}
}
