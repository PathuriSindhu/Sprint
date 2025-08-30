package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminPage {

	WebDriver driver ;
	public AdminPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
         // To click on My Appointments 
	
	@FindBy(partialLinkText="My Appointments") private WebElement Appointments;
	
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getAppointments() {
		return Appointments;
	}
}
