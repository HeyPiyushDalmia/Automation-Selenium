package SeleniumIntroduction;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class SSLCheck {
public static void main(String[] args)
{
	ChromeOptions options = new ChromeOptions();
	options.setAcceptInsecureCerts(true);
	// options.addExtensions("File path");  // this is used when we have to add the extension while automation
	
	// This is the way to add the proxy while using the automation to access some specific website which require proxy
/*	Proxy proxy = new Proxy();
	proxy.setHttpProxy("ipaddress:3007");
	options.setCapability("proxy", proxy);  */
	
	
	// to block chrome pop up 
	options.setExperimentalOption("excludeSwitches", Arrays.asList("disable-popup-blocking"));
	
	// to set the custome download directory
/*	Map<String, Object> prefs = new HashMap<String, Object>();
	prefs.put("download.default_directory", "/directory/path");
	options.setExperimentalOption("prefs", prefs);  */
	
	
	WebDriver driver = new ChromeDriver(options);
	driver.manage().window().maximize();
	driver.get("https://expired.badssl.com/");
	System.out.println(driver.getTitle());
	
}
}
