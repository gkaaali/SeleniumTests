package pages;

import elements.Button;
import models.User;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{
    @FindBy(xpath = "//input[@id='username']")
    private WebElement usernameInput;

    @FindBy(xpath = "//input[@id='password']")
    private WebElement passwordInput;

    @FindBy(xpath = "//button[@type='submit']")
    private Button loginButton;

    @FindBy(xpath = "//div[@id='flash']")
    private WebElement alertMessage;

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage enterUsername(String username) {
        type(usernameInput, username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        type(passwordInput, password);
        return this;
    }

    public void clickLogin() {
        loginButton.clickIn();
    }

    public void loginAs(String user, String password) {
        enterUsername(user);
        enterPassword(password);
        clickLogin();
    }

    public String getAlertText() {
        return getText(alertMessage);
    }

    public void loginAs(User user) {
        enterUsername(user.getUsername());
        enterPassword(user.getPassword());
        clickLogin();
    }
}
