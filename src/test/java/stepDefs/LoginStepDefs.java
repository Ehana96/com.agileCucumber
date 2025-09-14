package stepDefs;

import io.cucumber.java.en.*;

public class LoginStepDefs {
	 @Given("I am in the login page")
	    public void i_am_in_the_login_page() {
	        //TODO: Navigate to login page
	    }

	    @When("I insert valid email")
	    public void i_insert_valid_email() {
	        //TODO: Enter valid email
	    }

	    @When("I insert valid Password")
	    public void i_insert_valid_password() {
	    	    //TODO: Enter valid password
	    }

	    @When("I insert invalid email")
	    public void i_insert_invalid_email() {
	    	    //TODO: Enter invalid email
	    }

	    @When("I insert invalid Password")
	    public void i_insert_invalid_password() {
	    	    //TODO: Enter invalid password  
	    }

	    @When("I click on login button")
	    public void i_click_on_login_button() {
	        
	    }

	    @Then("I should be navigated to the Dashboard")
	    public void i_should_be_navigated_to_the_dashboard() {
	        
	    }

	    @Then("I should see an error message")
	    public void i_should_see_an_error_message() {
	       
	}
	    @When("I insert invalid {string} and {string}")
	    public void i_insert_invalid_and(String string, String string2) {
	        
	    }

}
