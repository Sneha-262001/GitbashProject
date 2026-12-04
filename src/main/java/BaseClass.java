import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class BaseClass {
@BeforeSuite
public void DatabaseCon() {
	System.out.println("connected with database");
}
	
	@BeforeClass
	public void launchBrowser() {
		System.out.println("launched browser");
	}
	
	@BeforeMethod
	public void login() {
		System.out.println("logged in");
	}
	
	@AfterMethod
	public void logout() {
		System.out.println("logged out");	
	}
	@AfterClass
	public void closeBrowser() {
		System.out.println("closed");
	}
	@AfterSuite
	public void DbClose() {
		System.out.println("connection closed");
	}
	
}
