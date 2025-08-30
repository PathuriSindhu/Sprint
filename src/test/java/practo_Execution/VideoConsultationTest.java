package practo_Execution;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
//import org.testng.annotations.Listeners;
//import org.testng.Reporter;
import org.testng.annotations.Test;
import baseClassUtility.BaseClass;
import genericUtility.ExcelUtility;
import objectRepository.HomePage;
import objectRepository.VideoConsultPage;
//@Listeners(listeners.ListenersImplementationClass.class)
public class VideoConsultationTest extends BaseClass {

	@Test
	public void videoconsultTest() throws EncryptedDocumentException, IOException, InterruptedException {
		
		//  Go to Home Page
		HomePage hp=new HomePage(driver);
		hp.getVideoconsult().click();
		// Go to video Consult Page
		VideoConsultPage vcp=new VideoConsultPage(driver);
		vcp.getConsult().click();
		vcp.getText().click();  
		// To read data from Excel file
		ExcelUtility ex=new ExcelUtility();
//		String data=ex.Toreadexcel("Doctor",1,6);
		String data=ex.Toreadexcel("Doctor",2,6);
		vcp.getText().sendKeys(data);
		Thread.sleep(5000);
		vcp.getContinuebutton().click();
		Thread.sleep(3000);	
		vcp.getPay().click();
		vcp.getUpiMethod().click();
		vcp.getUpiID().click();
		 //  To fetch the data from Excel Files 
	     String user=ex.Toreadexcel("Doctor",1,5);
	     vcp.getUpiID().sendKeys(user);
	     Thread.sleep(3000);
	     vcp.getBank().click();
	     String bank=ex.Toreadexcel("Doctor",1,7);
	     vcp.getBank().sendKeys(bank);
	     Thread.sleep(3000);
	     
	     // Validating if it is doing payment with incorrect details also 
	     Assert.assertFalse(true);
//	     String actualValue="Invalid VPA";
//		 String expectedValue=vcp.getInvaliddetails().getText();
//		 Assert.assertEquals(actualValue, expectedValue);
//		 Reporter.log("Invalid VPA",true);
}
}
