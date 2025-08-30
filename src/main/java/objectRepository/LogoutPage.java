package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutPage {

		WebDriver driver ;
		public LogoutPage(WebDriver driver) {
			this.driver=driver;
			PageFactory.initElements(driver,this);
		}
		    // To Click on Logout Link
		@FindBy(partialLinkText="Logout") private WebElement Logoutlink;
		
		public WebDriver getDriver() {
			return driver;
		}

		public WebElement getLogoutlink() {
			return Logoutlink;
		}
}
