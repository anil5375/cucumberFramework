package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriverException;
import pages.LoginPage;
import utils.DriverFactory;

public class LoginSteps {
    LoginPage loginPage = new LoginPage(DriverFactory.driver);

    @Given("User launches application")
    public void user_launches_application() throws InterruptedException {
        loginPage.openApplication();
    }
    @When("User Mouse hover on human icon")
    public void user_mouse_hover_on_human_icon() throws InterruptedException {
        Thread.sleep(5000);
        loginPage.hoverOverUserProfile();
    }

    @When("User enters username as {string} and password as {string}")
    public void user_enters_username_as_and_password_as(String string, String string2) {
        loginPage.enterEmail("anil5375@gmail.com");
        loginPage.enterPassword("Anil@123");
        loginPage.clickLoginButton();


         }








}

