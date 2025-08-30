package baseClassUtility;

import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import genericUtility.PropertiesUtility;

public class BaseClasstwo {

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
	driver.close();
}

}
