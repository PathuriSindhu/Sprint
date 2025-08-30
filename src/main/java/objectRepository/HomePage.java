package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	WebDriver driver;
	public HomePage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	    // To click on Book Test
	@FindBy(xpath="//span[text()='Book test']") private WebElement booktest;
	
	@FindBy(id="locationInput") private WebElement location;
	@FindBy(xpath= "//input[@class='c-search__input citylist']") private WebElement cityname;
	@FindBy(xpath="//div[@class='c-search__suggestion']")private WebElement searchcontainer;
	@FindBy(xpath="(//div[text()='Bangalore'])[1]") private WebElement city;
	
//	@FindBy(xpath="//input[@type='text']") private WebElement city;
//	@FindBy(xpath="(//div[text()='Agra'])[1]") private WebElement cityname;
	
	      // To click and ADD TO CART
	@FindBy(xpath="//div[text()='Thyroid Profile']") private WebElement thyroid;
	@FindBy(xpath="//div[text()='Add to Cart']") private WebElement cart;
	@FindBy(xpath="//div[text()='Complete Blood Count']") private WebElement bloodcount;
	@FindBy(xpath="//div[text()='Add to Cart']") private WebElement Addcart;
	       // To click on Admin Link
	@FindBy(xpath="(//span[text()='admin'])[2]") private WebElement admin;
	       // Click on Read Articles Link
	@FindBy(xpath="//span[text()='Read articles']") private WebElement article;
	        // Click on Video Consult link 
	@FindBy(xpath="//div[text()='Video Consult']") private WebElement videoconsult;
	

	public WebElement getAdmin() {
		return admin;
	}
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getBooktest() {
		return booktest;
	}
	public WebElement getThyroid() {
		return thyroid;
	}
	public WebElement getCart() {
		return cart;
	}
	public WebElement getBloodcount() {
		return bloodcount;
	}
	public WebElement getAddcart() {
		return Addcart;
	}
	public WebElement getLocation() {
		return location;
	}
	
	public WebElement getCityname() {
		return cityname;
	}
	public WebElement getCity() {
		return city;
	}
	public WebElement getSearchcontainer() {
		return searchcontainer;
	}
	public WebElement getArticle() {
		return article;
	}
	public WebElement getVideoconsult() {
		return videoconsult;
	}

}
