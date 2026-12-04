package Example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class ReadDataFromCMD {
@Test
public void readData() {
	
	WebDriver driver=null;
	String Browser = System.getProperty("browser");
	if(Browser.equalsIgnoreCase("firefox")) {
		driver=new FirefoxDriver();
		
	}
	
	driver.get(System.getProperty("url"));
	
}
}
