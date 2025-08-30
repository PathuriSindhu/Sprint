package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AppointmentsPage {

	WebDriver driver;
	public AppointmentsPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	    // To cancel the Appointment    
	  
	@FindBy(xpath="(//div[text()='View Details'])[1]") private WebElement doctorprofile; 
//	@FindBy(xpath="(//div[text()='View Details'])[2]") private WebElement doctorprofile; 
	@FindBy(partialLinkText="Cancel Appointment") private WebElement cancelclick;
	@FindBy(xpath="//button[text()='Yes, go ahead']") private WebElement ahead;
	@FindBy(xpath="(//div[@class='c-sdui-action-line'])[2]") private WebElement cancelbutton;
    @FindBy(xpath="//div[text()='Proceed']") private WebElement proceedbutton;   
       
//	@FindBy(xpath="//div[@data-qa-id='form-radio-option-0']") private WebElement option;
//	@FindBy(xpath="//span[text()='Yes, I want to cancel']") private WebElement yescancel;
	@FindBy(xpath="//*[@id=\"container\"]/div[2]/div/div[1]") private WebElement cancelsuccessful;
	
	    // To reschedule the Appointment  (//div[@class='c-sdui-action-line'])[1]
	
	@FindBy(xpath="(//div[text()='View Details'])[1]") private WebElement viewdetails;
	@FindBy(partialLinkText="Reschedule Appointment") private WebElement rescheduleAppointment;
	@FindBy(xpath="(//div[@class='u-t-capitalize'])[4]") private WebElement Date;
	 @FindBy(xpath="(//div[@class=\"c-day-session__body pure-g\"]/div)[2]") private WebElement Time;

	//	@FindBy(xpath="//div[text()='Sun, 31 Aug']") private WebElement Date;
//  @FindBy(xpath="//span[text()='12:30 PM']") private WebElement Time;
	@FindBy(xpath="//button[text()='Confirm Appointment']") private WebElement confirmAppointment;
	@FindBy(xpath="//span[text()='Appointment Confirmed']") private WebElement confirmed;
	
	
	// To cancel the Appointment
	public WebDriver getDriver() {
		return driver;
	}
	
	public WebElement getDoctorprofile() {
		return doctorprofile;
	}
	public WebElement getCancelclick() {
		return cancelclick;
	}
	public WebElement getCancelsuccessful() {
		return cancelsuccessful;
	}
	//	public WebElement getOption() {
//		return option;
//	}
//	public WebElement getYescancel() {
//		return yescancel;
//	}
	public WebElement getAhead() {
		return ahead;
	}
	public WebElement getCancelbutton() {
		return cancelbutton;
	}

	public WebElement getProceedbutton() {
		return proceedbutton;
	}
	
	//To reschedule the Appointment
	
	public WebElement getViewdetails() {
		return viewdetails;
	}
	public WebElement getRescheduleAppointment() {
		return rescheduleAppointment;
	}
	public WebElement getDate() {
		return Date;
	}
	public WebElement getTime() {
		return Time;
	}
	public WebElement getConfirmAppointment() {
		return confirmAppointment;
	}

	public WebElement getConfirmed() {
		return confirmed;
	}
	
}
