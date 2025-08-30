package practo_Execution;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import baseClassUtility.BaseClass;
import objectRepository.AdminPage;
import objectRepository.AppointmentsPage;
import objectRepository.HomePage;
//@Listeners(listeners.ListenersImplementationClass.class)
public class RescheduleAppointmentTest extends BaseClass {

	@Test
	public void RescheduleTest() throws EncryptedDocumentException, IOException, InterruptedException {
		
		// Step 1 : Go to Home Page
		HomePage hp=new HomePage(driver);
		// Step 2 : Click on Admin link
		hp.getAdmin().click();
		// Step 3 : Go to Admin Page
		AdminPage ap=new AdminPage(driver);
		// Step 4 : Click on My Appointments link
		ap.getAppointments().click();
		// Step 5 : Go to Appointments Page
		AppointmentsPage app=new AppointmentsPage(driver);
		// Step 6 : To view and click on it
		JavascriptExecutor jse= (JavascriptExecutor) driver;
		jse.executeScript("arguments[0].scrollIntoView(true)", app.getViewdetails());
		// Step 7 : Click on doctor profile 
		app.getViewdetails().click();
		jse.executeScript("arguments[0].scrollIntoView(true)", app.getRescheduleAppointment());
		// Step 8 : Click on Reschedule Link 
		app.getRescheduleAppointment().click();
		// Step 9 : Select date and time 
		app.getDate().click();
		app.getTime().click();
		// Step 10 : Click on confirm appointment
		app.getConfirmAppointment().click();
		Thread.sleep(1000);
		
        // Step 11 :  Validating if the Appointment is rescheduled or not
		String actualValue="Appointment Confirmed";
		String expectedValue=app.getConfirmed().getText();
		Assert.assertEquals(actualValue, expectedValue);
		Reporter.log("Appointment Confirmed",true);
		
	}
}
