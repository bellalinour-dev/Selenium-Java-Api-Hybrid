package com.tests.automation.step_definitions;


import com.tests.automation.actions.SeleniumUtils;
import org.openqa.selenium.WebElement;

import com.tests.automation.page_objects.NewsletterPage;
import com.tests.automation.utils.ConfigFileReader;
import com.tests.automation.actions.Validations;


import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;



public class NewsletterStepDefinition {

	NewsletterPage newsletter = new NewsletterPage();
	ConfigFileReader configFileReader = new ConfigFileReader();
	SeleniumUtils seleniumUtils = new SeleniumUtils();
	Validations validations = new Validations();


	@When("Je saisis une adresse mail valide")
	public void jeSaisisUneAdresseMailValide() {
		seleniumUtils.writeText(NewsletterPage.getNewLetterPageField(), configFileReader.getProperty("home.email"));
	}

	@When("clique sur Subscribe")
	public void cliqueSurSubscribe() {
		seleniumUtils.click(NewsletterPage.getSubsribeButton());
	}

	@Then("le message suivant doit apparaitre Message {string}")
	public void leMessageSuivantDoitApparaitre(String Message) throws InterruptedException {
		Thread.sleep(3000);
		validations.assertEquals(
			    NewsletterPage.getSubsribeResult(),
			    Message
			);
	}

	@When("Je saisis une adresse mail invalide mail {string}")
	public void jeSaisisUneAdresseMailInvalideMail(String mail) {
		seleniumUtils.writeText(NewsletterPage.getNewLetterPageField(), mail);

	}

	@Then("le message Newsletter suivant doit apparaitre Message1 {string}")
	public void leMessageNewsletterSuivantDoitApparaitreMessage1(String Message1) throws InterruptedException {

			    validations.assertEquals(NewsletterPage.geterrorMessage(), Message1);
			}

	}

