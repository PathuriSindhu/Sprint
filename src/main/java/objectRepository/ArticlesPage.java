package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ArticlesPage {

	WebDriver driver;
	public ArticlesPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	  
	  @FindBy(xpath="//span[text()='Healthy Eating']") private WebElement health;
	  @FindBy(xpath="//h2[text()='3 Health Myths to Leave Behind in The New Year']") private WebElement clickonarticle;
//	  @FindBy(xpath="//*[@id=\"feedContentContainer\"]/div/div/div[2]/div[2]/div[4]/div[1]/div/div[2]/i[1]") private WebElement likeit;
	  @FindBy(xpath="//div[text()='Diet']") private WebElement diet;
	  @FindBy(xpath="//h2[text()='Want to Lose Some Weight During the Pandemic, while at Home?']") private WebElement articletwo;

	  @FindBy(xpath="//h1[text()='Want to Lose Some Weight During the Pandemic, while at Home?']") private WebElement textgetting;
	
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getHealth() {
		return health;
	}
	public WebElement getClickonarticle() {
		return clickonarticle;
	}
//	public WebElement getLikeit() {
//		return likeit;
//	}
	public WebElement getDiet() {
		return diet;
	}
	public WebElement getArticletwo() {
		return articletwo;
	}
	public WebElement getTextgetting() {
		return textgetting;
	}
	
}
