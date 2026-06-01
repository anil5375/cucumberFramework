package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    WebDriver driver;

    // Assuming you have a constructor like this
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[text()=' Continue to ']//a")
    private WebElement continueToMCButton;

    @FindBy(xpath ="//div/a[@title='Log In']" )
    private WebElement loginclick;

    // Locate the user icon on the page
    @FindBy(xpath = "//div[@class='user_before_login blp']//span")
    private WebElement userProfileIcon;

    @FindBy(xpath = "//input[@id='useremailel']")
    private WebElement emailInput;

    @FindBy(xpath = "//input[@id='userpassword']")
    private WebElement passwordInput;

    @FindBy(xpath = "//button[@class='continue login_verify_btn']")
    private WebElement loginButton;

    @FindBy(xpath = "(//div[@class='loginwithTab'])/ul//li[@class='tbItm signup_ctc']")
    private WebElement loginWithEmailTab;



    public void openApplication() {
        driver.get("https://www.moneycontrol.com/");
        // WebElement element = driver.findElement(continuetoMC);
        if (continueToMCButton.isDisplayed()) {
            System.out.println("Continue to MC button is displayed.");
            continueToMCButton.click();
            Actions actions = new Actions(driver);
            actions.moveToElement(userProfileIcon).perform();
            actions.click();
        } else {
            Actions actions = new Actions(driver);
            actions.moveToElement(userProfileIcon).perform();
            actions.click();

        }
    }
    // Method to hover over the user icon
    public void hoverOverUserProfile() throws InterruptedException {

        loginclick.isDisplayed();
        loginclick.click();
        Thread.sleep(2000);
        driver.switchTo().frame("myframe");
        Thread.sleep(5000);
        loginWithEmailTab.click();
    }

    public void enterEmail(String email) {
        emailInput.sendKeys(email);
    }

    public void enterPassword(String password) {
        passwordInput.sendKeys(password);
    }

    public void clickLoginButton() {
        loginButton.click();
    }





}