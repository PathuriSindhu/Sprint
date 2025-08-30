package baseClassUtility;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import genericUtility.PropertiesUtility;
//import objectRepository.AdminPage;
//import objectRepository.HomePage;
import objectRepository.LoginPage;
//import objectRepository.LogoutPage;

public class BaseClass {
	
	public WebDriver driver;
	public static WebDriver sdriver;
    PropertiesUtility pro=new PropertiesUtility();

@BeforeClass
public void launch() throws IOException  
{
	    // To Launch the Browser 
	String Browser=pro.Toreaddata("Browser");
	
	if(Browser.equalsIgnoreCase("chrome"))
	{
		driver=new ChromeDriver();
	}
	else if(Browser.equalsIgnoreCase("firefox"))
	{
		driver=new FirefoxDriver();
	}
	else 
	{
		driver=new EdgeDriver();
	}
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	
	String url = pro.Toreaddata("Url");
	driver.get(url);
	
	sdriver =driver;
	
}

@AfterClass
public void close() {
	 // To Close the Browser 
	driver.quit();
}

@BeforeMethod

public void login() throws EncryptedDocumentException, IOException, InterruptedException 
{
	   // To Perform Login Actions 
	LoginPage lg=new LoginPage(driver);
	lg.getLoginlink().click();
	lg.getLogin().click();
	String User=pro.Toreaddata("UserName");
	lg.getMobile().sendKeys(User);
	String pass=pro.Toreaddata("Password");
	lg.getPassword().sendKeys(pass);
	lg.getClick().click();
	lg.getFindDoctor().click();
}

@AfterMethod

public void logout() {
	
	    // To Perform Logout Actions
//	HomePage hp=new HomePage(driver);
//	hp.getAdmin().click();
//	AdminPage ap=new AdminPage(driver);
//	ap.getAppointments().click();
//	hp.getAdmin().click();
//	LogoutPage lp=new LogoutPage(driver);
//	lp.getLogoutlink().click();
}


}
