package elements;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Button extends BaseElement{
    public Button(WebElement webElement, WebDriverWait wait) {
        super(webElement, wait);
    }

    public void clickIn() {
        wait.until(ExpectedConditions.elementToBeClickable(webElement)).click();
    }
}
