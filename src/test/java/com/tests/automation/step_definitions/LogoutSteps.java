package com.tests.automation.step_definitions;

import com.tests.automation.page_objects.LogoutPage;
import com.tests.automation.actions.SeleniumUtils;
import com.tests.automation.utils.ConfigFileReader;
import com.tests.automation.actions.Validations;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LogoutSteps {
	
	LogoutPage logoutPage = new LogoutPage();
	ConfigFileReader configFileReader = new ConfigFileReader();
	SeleniumUtils seleniumUtils = new SeleniumUtils();
	Validations validations = new Validations();
	
	@When("Je clique sur le bouton Logout")
	public void jeCliqueSurLeBoutonLogout() {
        seleniumUtils.click(LogoutPage.getLogoutButton());
	}
	
	
	@Then("Je me redirige vers la page home login {string}")
	public void jeMeRedirigeVersLaPageHomeLogin(String login) {
		validations.assertEquals(LogoutPage.getLoginPage(), login);
	}



}