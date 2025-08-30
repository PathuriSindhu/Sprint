package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FindDoctors {

	WebDriver driver;
	public FindDoctors(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	// For booking an Appointment
	
	@FindBy(xpath="//input[@data-qa-id='omni-searchbox-keyword']") private WebElement search;
	@FindBy(xpath="//div[text()='Dentist']") private WebElement dentist;
	@FindBy(xpath="(//button[text()='Book Clinic Visit'])[2]") private WebElement clinicVisit; 
	
	@FindBy(xpath="(//button[@data-qa-id='View Profile_button'])[1]") private WebElement profile;
//	@FindBy(xpath="(//div[@class='u-t-capitalize'])[1]") private WebElement Date;   // For Selecting today date
	@FindBy(xpath="(//div[@class='u-t-capitalize'])[2]") private WebElement Date;   // For Selecting tomorrow date 
//	@FindBy(xpath="(//div[@class='u-t-capitalize'])[3]") private WebElement Date;   // For Selecting particular date 
    @FindBy(xpath="(//div[@class=\"c-day-session__body pure-g\"]/div)[1]") private WebElement Time;
    
//	@FindBy(xpath="//h2[text()='Dr. K A Mohan']") private WebElement profile;
//	@FindBy(xpath="//div[text()='Wed, 3 Sep']") private WebElement Date;
//	@FindBy(xpath="//span[text()='11:30 AM']") private WebElement Time ;
	
//	@FindBy(xpath="//h2[text()='Dr. Sumanth Shetty']") private WebElement profile;
//	@FindBy(xpath="//div[text()='Wed, 3 Sep']") private WebElement Date;
//	@FindBy(xpath="//span[text()='11:40 AM']") private WebElement Time ;
	
// @FindBy(xpath="//h2[text()='Dr. Raju Srinivas']") private WebElement profile;
//	@FindBy(xpath="//div[text()='Wed, 3 Sep']") private WebElement Date;
//	@FindBy(xpath="//span[text()='12:00 PM']") private WebElement Time ;
	
	@FindBy(xpath="//button[@data-qa-id='book_button']") private WebElement BookAppointment;
	@FindBy(xpath="//button[text()='Confirm Clinic Visit']") private WebElement click;  
	@FindBy(xpath="//button[text()='Verify']") private WebElement verifybutton;
	@FindBy(xpath="//span[text()='Appointment Confirmed']") private WebElement AppointConfirm;
	
	// For canceling an appointment

	@FindBy(partialLinkText="Cancel Appointment") private WebElement cancel;
	@FindBy(xpath="//button[text()='Yes, go ahead']") private WebElement goahead;
	
	
	// For rescheduling an appointment
	@FindBy(partialLinkText="Reschedule Appointment") private WebElement reschedulebutton;
	@FindBy(xpath="//div[text()='Sat, 30 Aug']") private WebElement reschDate;
	@FindBy(xpath="//span[text()='09:30 AM']") private WebElement reschTime;
	@FindBy(xpath="//*[@id=\"container\"]/div[2]/div[2]/div[1]/div[4]/button") private WebElement reschConfirm;
	
	
	// To Book an Appointment without Login Action 
	@FindBy(xpath="//div[text()='Book Clinic Visit']") private WebElement BookClinicVisit;
	 // select Date and Time 
	@FindBy(xpath="//button[text()='Continue']") private WebElement Continuebutton;
	@FindBy(xpath="//div[text()='This Field is Mandatory']") private WebElement Invalidoption;
	@FindBy(xpath="//*[@id=\"container\"]/div[2]/div/div[2]/div[2]/div/div[3]") private WebElement msg;

	// Not Required 
	@FindBy(xpath="//input[@placeholder='Mobile Number']") private WebElement MobileNo;
	@FindBy(xpath="//span[text()='Send OTP']") private WebElement OTP;
	@FindBy(xpath="//input[@placeholder='Please enter the 6 digit OTP here to verify']") private WebElement EnterOTP;
	@FindBy(id="phoneMigrationOtp") private WebElement continuebooking;
	
	
	
	
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getSearch() {
		return search;
	}
	public WebElement getGoahead() {
		return goahead;
	}
	public WebElement getVerifybutton() {
		return verifybutton;
	}
	public WebElement getDentist() {
		return dentist;
	}
	public WebElement getProfile() {
		return profile;
	}
	public WebElement getBookAppointment() {
		return BookAppointment;
	}
	public WebElement getDate() {
		return Date;
	}
	public WebElement getTime() {
		return Time;
	}
	public WebElement getClick() {
		return click;
	}
	public WebElement getAppointConfirm() {
		return AppointConfirm;
	}
	public WebElement getCancel() {
		return cancel;
	}
	public WebElement getReschedulebutton() {
		return reschedulebutton;
	}
	public WebElement getReschDate() {
		return reschDate;
	}
	public WebElement getReschTime() {
		return reschTime;
	}
	public WebElement getReschConfirm() {
		return reschConfirm;
	}
	public WebElement getClinicVisit() {
		return clinicVisit;
	}
	 
	// To Book an Appointment without login Action
	
	public WebElement getBookClinicVisit() {
		return BookClinicVisit;
	}
	public WebElement getMobileNo() {
		return MobileNo;
	}
	public WebElement getOTP() {
		return OTP;
	}
	public WebElement getEnterOTP() {
		return EnterOTP;
	}
	public WebElement getContinuebooking() {
		return continuebooking;
	}
	public WebElement getContinuebutton() {
		return Continuebutton;
	}
	public WebElement getInvalidoption() {
		return Invalidoption;
	}
	public WebElement getMsg() {
		return msg;
	}
	
	
}