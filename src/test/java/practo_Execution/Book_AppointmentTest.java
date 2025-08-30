package practo_Execution;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;
import baseClassUtility.BaseClass;
import objectRepository.FindDoctors;
import objectRepository.LoginPage;
//@Listeners(listeners.ListenersImplementationClass.class)
public class Book_AppointmentTest extends BaseClass {

	@Test
	public void BookAppointmentTest() throws EncryptedDocumentException, IOException, InterruptedException {
		
		//  Go to the Login Page
		LoginPage lg=new LoginPage(driver);
		// Click on FindDoctor Link
		lg.getFindDoctor().click();
		// Go to the FindDoctors Page
		FindDoctors fd=new FindDoctors(driver);
		//Click on Search bar
		fd.getSearch().click();
		
//		ExcelUtility ex=new ExcelUtility();
//		String data=ex.Toreadexcel("Doctor",1,2);
//		fd.getSearch().sendKeys(data);
		
		// Enter the Doctor Specialization in SearchBar
		fd.getDentist().click();
		fd.getClinicVisit().click();
		// Click on view Profile and view doctor profile
//		fd.getProfile().click();
		
		 // To view the text and click on it
	    JavascriptExecutor jse= (JavascriptExecutor) driver;
//		jse.executeScript("arguments[0].scrollIntoView(true)", fd.getProfile());
//     	fd.getProfile().click();
	    
 	    //  WebDriverUtility (To switch the window from parent to child)
//		WebDriverUtility web=new WebDriverUtility();
//		web.toSwitchtheWindow(driver);

//		fd.getBookAppointment().click();
		Thread.sleep(1000);
		// select date and time 
		fd.getDate().click();
		fd.getTime().click();
		jse.executeScript("arguments[0].scrollIntoView(true)", fd.getClick());
		//Click on continue to book an appointment
		Thread.sleep(2000);
		fd.getClick().click();
		Thread.sleep(30000);
		// Enter OTP and click on verify button
		fd.getVerifybutton().click();
		Thread.sleep(2000);
	
		// Validating if the appointment is booked or not 
		String actualValue="Appointment Confirmed";
		String expectedValue=fd.getAppointConfirm().getText();
		Assert.assertEquals(actualValue, expectedValue);
		Reporter.log("Appointment Confirmed",true);
	}
}
