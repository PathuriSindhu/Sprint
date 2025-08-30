package practo_Execution;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import baseClassUtility.BaseClass;
import objectRepository.HomePage;
import objectRepository.AdminPage;
import objectRepository.AppointmentsPage;
@Listeners(listeners.ListenersImplementationClass.class)
public class Cancel_AppointmentTest extends BaseClass{

	@Test
	public void CancelTest() throws EncryptedDocumentException, IOException, InterruptedException {
		
		// Step 1 : Go to HomePage
		HomePage hp=new HomePage(driver);
		// Step 2 : Click on Admin link
		hp.getAdmin().click();
		// Step 3 : Go to Admin Page
		AdminPage ap=new AdminPage(driver);
		// Step 4 : Click on My appointments
		ap.getAppointments().click();
		//  Step 5 : Go to Appointments Page
		AppointmentsPage app=new AppointmentsPage(driver);
		
		 // Step 6 : To view and click on it
	     JavascriptExecutor jse= (JavascriptExecutor) driver;
		 jse.executeScript("arguments[0].scrollIntoView(true)", app.getDoctorprofile());
		 //Step 7 : Click on Doctor Profile 
		 app.getDoctorprofile().click();
		 jse.executeScript("arguments[0].scrollIntoView(true)", app.getCancelclick());
		 app.getCancelclick().click();
		 app.getAhead().click();
		 Thread.sleep(2000);
//		 app.getCancelbutton().click();
//		 app.getProceedbutton().click();
 
//		app.getOption().click();
//		app.getYescancel().click();
		
		 //Step 8 : Validating if the appointment cancelled or not 
		String actualValue="Appointment Cancelled!";
		String expectedValue=app.getCancelsuccessful().getText();
		Assert.assertEquals(actualValue, expectedValue);
		Reporter.log("Appointment Cancelled!",true);
	}
}

