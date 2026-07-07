package StepDefination;

import BaseLayer.BaseClass;
import PageLayer.RegisterPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegisterPageStep extends BaseClass{
	
	private static RegisterPage registerPage;

	@Given("user open register page url browser")
	public void user_open_register_page_url_browser() {
	    BaseClass.initialization();
	}

	@When("user enter first name and last name")
	public void user_enter_first_name_and_last_name() {
	     registerPage = new RegisterPage();
	     registerPage.enterFirstNameAndLastName("Rohit", "Sharma");
	}

	@When("user enter username and password")
	public void user_enter_username_and_password() throws InterruptedException {
	   
		registerPage.enterUserNameAndPassword("rohit45@gmail.com", "12345");
	}

//	@When("user select date, month and year")
//	public void user_select_date_month_and_year()  {
//	
//		registerPage.selectDateMonthAndYear("10", "March", "2002");
//	}

//	@When("user select gender")
//	public void user_select_gender() {
//		
//		registerPage.selectGender("Custom");
//	
//	}

	@Then("user click on register button")
	public void user_click_on_register_button() throws InterruptedException {
	 
		registerPage.clickOnRegisterButton();
		
		Thread.sleep(3000);
		
		driver.quit();
	}
	
	


	
}
