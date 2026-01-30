package pl.projekt.tests;

import models.User;
import org.testng.annotations.Test;
import pages.LoginPage;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class Logintest extends BaseTest {

    @Test
    public void shouldLoginWithFakerData() {
        LoginPage loginPage = new LoginPage(driver);

        User randomUser = User.builder().build();
        loginPage.loginAs(randomUser);

        assertThat(loginPage.getAlertText()).contains("Your username is invalid!");
    }
}
