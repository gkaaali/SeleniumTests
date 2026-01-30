package elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseElement {
    protected WebElement webElement;
    protected WebDriverWait wait;

    public BaseElement(WebElement webElement, WebDriverWait wait) {
        this.webElement = webElement;
        this.wait = wait;
    }

    public boolean isDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(webElement)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
