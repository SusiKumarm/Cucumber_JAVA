package com.stepdef;

import java.io.IOException;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.pojo.FaceBookPojo;
import com.utils.LibGloabal;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;
import io.cucumber.datatable.DataTable;
//import junit.framework.Assert;

public class FacebookPageSteps extends LibGloabal {

	FaceBookPojo fb;


	@Given("User launch the browser")
	public void user_launch_the_browser() {
		fb = new FaceBookPojo();
		getDriver();
	}

	@Given("User enters the url")
	public void user_enters_the_url() throws InterruptedException {
		Thread.sleep(2000); // small pause before loading
		getUrl("https://www.facebook.com/");
		
	}



	@SuppressWarnings("deprecation")
	@When("User enters the username and password")
	public void user_enters_the_username_and_password(DataTable table) {

		List<String> asList = table.asList();
		String string = asList.get(0);
		String s2 = asList.get(1);
		System.out.println("[password is" + s2);



		List<List<String>> asLists = table.asLists();
		List<String> zerothrow = asLists.get(0);
		String firstColum = zerothrow .get(1);



		driver.findElement(By.id("email")).sendKeys(firstColum);
		driver.findElement(By.id("pass")).sendKeys("dyjfkgj");  

		//Assert.assertEquals(false, true);
	}

	@When("User enters username {string} and password {string}")
	public void user_enters_username_and_password(String username, String password) {
		fb = new FaceBookPojo();
		typeText(fb.getTxtUser(), username);
		typeText(fb.getTxtPass(), password);
	}

	@When("User clicks on login button")
	public void user_clicks_on_login_button() {
		fb = new FaceBookPojo();
		clickElement(fb.getBtnLogIn());
	}



	@Then("User navigates login failure page")
	public void user_navigates_login_failure_page() {

	}






}
