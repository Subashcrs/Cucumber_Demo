package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    @FindBy(xpath = "//input[contains(@id,'Email')]")
    WebElement Email;

    @FindBy(xpath = "//input[contains(@id,'Password')]")
    WebElement Password;

    @FindBy(xpath = "//button[contains(text(),'Log in')]")
    WebElement LoginButton;

    @FindBy(xpath = "//*[@id=\"navbarText\"]/ul/li[3]/a")
    WebElement Logout;

    public void email(String email) {
        Email.clear();
        Email.sendKeys(email);
    }

    public void password(String password) {
        Password.clear();
        Password.sendKeys(password);
    }

    public void clickLoginButton() {
        LoginButton.click();
    }

    public void clickLogoutButton() {
        Logout.click();
    }
}
