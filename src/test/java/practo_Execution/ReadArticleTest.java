package practo_Execution;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import baseClassUtility.BaseClass;
import genericUtility.WebDriverUtility;
import objectRepository.ArticlesPage;
import objectRepository.HomePage;
@Listeners(listeners.ListenersImplementationClass.class)
public class ReadArticleTest extends BaseClass{

	@Test
	public void ArticleTest() throws EncryptedDocumentException, IOException, InterruptedException {
		
		// Go to Home Page
		HomePage hp=new HomePage(driver);
		hp.getArticle().click();
		  
		   //WebDriver Utility
		WebDriverUtility web=new WebDriverUtility();
		web.toSwitchtheWindow(driver);
		  // Go to ArticlesPage
		ArticlesPage ap=new ArticlesPage(driver);
		ap.getHealth().click();
		  // To view and click on it
	    JavascriptExecutor jse= (JavascriptExecutor) driver;
		jse.executeScript("arguments[0].scrollIntoView(true)", ap.getClickonarticle());
		ap.getClickonarticle().click();
		Thread.sleep(3000);
		driver.navigate().back();
		  // To like the article and sharing it 
		ap.getDiet().click();
		ap.getArticletwo().click();
		Thread.sleep(2000);
		
		   // Validation
		String actualValue="Want to Lose Some Weight During the Pandemic, while at Home?";
		String expectedValue=ap.getTextgetting().getText();
		Assert.assertEquals(actualValue, expectedValue);
		Reporter.log("Want to Lose Some Weight During the Pandemic, while at Home?",true);
}
}
