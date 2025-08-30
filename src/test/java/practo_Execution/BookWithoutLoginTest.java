package practo_Execution;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
//import org.testng.Reporter;
import org.testng.annotations.Test;

import baseClassUtility.BaseClasstwo;
import objectRepository.FindDoctors;
import objectRepository.LoginPage;

//@Listeners(listeners.ListenersImplementationClassWithoutLogin.class)
public class BookWithoutLoginTest extends BaseClasstwo {
	
	@Test
	public void BookwithoutLoginTest() throws EncryptedDocumentException, IOException, InterruptedException {
		
		//  Go to the Login Page
		LoginPage lg=new LoginPage(driver);
		// Click on FindDoctor Link
		lg.getFindDoctor().click();
		// Go to the FindDoctors Page
		FindDoctors fd=new FindDoctors(driver);
		//Click on Search bar
		fd.getSearch().click();
		Thread.sleep(2000);
		// To fetch the data from Excel file
//		ExcelUtility ex=new ExcelUtility();
//		String data=ex.Toreadexcel("Doctor",1,2);
//		fd.getSearch().sendKeys(data);
		fd.getDentist().click();
		fd.getClinicVisit().click();

		     //To view and click on the text 
//		JavascriptExecutor jse= (JavascriptExecutor) driver;
//		jse.executeScript("arguments[0].scrollIntoView(true)", fd.getProfile());
//		fd.getProfile().click();

		// Select Date and Time
		fd.getDate().click();
		fd.getTime().click();
		//Click on Mobile Number and leave it blank 
		fd.getMobileNo().click();
		fd.getMsg().click();
		
		// Validating if it is booking an appointment without Login 
		
		Assert.assertFalse(true);
//		String actualValue="This Field is Mandatory";
//		String expectedValue=fd.getInvalidoption().getText();
//		Assert.assertEquals(actualValue, expectedValue);
//		Reporter.log("This Field is Mandatory",false);
		
}
}
