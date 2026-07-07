package PageLayer;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import BaseLayer.BaseClass;

public class RegisterPage extends BaseClass{

	// Create Object Repository using Page Object model with Page Factory
	
	
	@FindBy(xpath="//input[@id='_R_1cl2p4jikacppb6amH1_']")
	private WebElement firstName;
	
	@FindBy(xpath="//input[@id='_R_1kl2p4jikacppb6amH1_']")
	private WebElement lastName;
	
	@FindBy(xpath="//div[@id='_r_3_']")
	private WebElement day;
	
	@FindBy(xpath="//span[text()='Month']")
	private WebElement month;
	
	@FindBy(xpath="//span[text()='Year']")
	private WebElement year;
	
	@FindBy(xpath="//span[text()='Select your gender']")
	private WebElement gender;
	
	@FindBy(xpath="//input[@id='_R_6ad8p4jikacppb6amH1_']")
	private WebElement uName;
	
	@FindBy(xpath="//input[@id='_R_clap4jikacppb6amH1_']")
	private WebElement password;
	
	@FindBy(xpath="//span[text()='Submit' and @class='x193iq5w xeuugli x1fj9vlw x13faqbe x1vvkbs xt0psk2 xt4736n x1havqas x1f0sm9e x12qp5cl xzsf02u x1yc453h']")
	private WebElement submit;
	
	
	
	// initialize the object repository using PageFactory.initElements() method in construction
	
	public RegisterPage() {
		PageFactory.initElements(driver, this);
	} 
	
	
	// Create Associate Methods for each and every object repository without 
	// entering test data and as per the feature file step wise
	
	public void enterFirstNameAndLastName(String FirstName, String LastName) {
		
		firstName.sendKeys(FirstName);
		lastName.sendKeys(LastName);
		
	}
	
	
	public void enterUserNameAndPassword(String UserName, String Password) throws InterruptedException {
		
		uName.sendKeys(UserName);
		Thread.sleep(2000);
		System.out.println("username Entered");
		
		password.sendKeys(Password);
		
		System.out.println("password Entered");
	}
	
//	public void selectDateMonthAndYear(String Date,String Month, String Year)  {
//		
//		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
//		wait.until(ExpectedConditions.elementToBeClickable(day)).click();
//		
//		List<WebElement> dayOptions = driver.findElements(By.xpath("//div[@id='_r_4_' and @role='listbox']/div[@role='option']"));
//		
//		for(WebElement d: dayOptions) {
//			if(d.getText().trim().equals(Date)) {
//				d.click();
//				break;
//			}
//		}
//		
//		
//		
//		wait.until(ExpectedConditions.elementToBeClickable(month)).click();
//		
//		
//		List<WebElement> monthOptions= driver.findElements(By.xpath("//div[@id='_r_a_' and @role='listbox']/div[@role='option']"));
//		
//		for(WebElement m : monthOptions) {
//			
//			if(m.getText().trim().equals(Month)) {
//				
//				m.click();
//				break;
//			}
//		}
//		
//		
//		wait.until(ExpectedConditions.elementToBeClickable(year)).click();
//		
//		List<WebElement> yearOptions= driver.findElements(By.xpath("//div[@id='_r_g_' and @role='listbox']/div[@role='option']"));
//		
//		for(WebElement y : yearOptions) {
//			if(y.getText().trim().equals(Year)) {
//				y.click();
//				break;
//			}
//			
//		}
//		
//	}
	
//	public void selectGender(String Gender) {
//		
//		gender.click();
//
//		List<WebElement> genders= driver.findElements(By.xpath("//div[@role='listbox' and @id='_R_mad6p4jikacppb6amH3_']"));
//		
//		for(WebElement gender : genders) {
//			if(gender.getText().equals(Gender)) {
//				gender.click();
//				break;
//			}
//		}
//	}
	
	public void clickOnRegisterButton() throws InterruptedException {
		
		submit.click();
		Thread.sleep(4000);
	}
	
	
}
