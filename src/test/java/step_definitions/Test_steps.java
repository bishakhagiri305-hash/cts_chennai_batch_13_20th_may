package step_definitions;

import io.cucumber.java.en.Given;

public class Test_steps {
	
	@Given("user navigates to LoginPage")
	public void user_is_on_home_page() {
		System.oout.println("=============user_is_on_home_page()===========");
	   
	}

	@When("I enter Username and Password")
	public void i_enter_username_and_password() {
	    
	}

	@Then("login should be successful")
	public void login_should_be_successful() {
	   
	}

	@Given("User is on Home Page")
	public void user_is_on_home_page() {
	    
	}

	@When("User Navigate to LogIn Page")
	public void user_navigate_to_log_in_page() {
	    
	}

	@When("User enters UserName and Password")
	public void user_enters_user_name_and_password() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@Then("Message displayed Login Successfully")
	public void message_displayed_login_successfully() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@When("User Logout from the Application")
	public void user_logout_from_the_application() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@Then("Message displayed Logout Successfully")
	public void message_displayed_logout_successfully() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}


}
