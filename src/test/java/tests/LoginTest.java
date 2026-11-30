package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.By;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTest extends BaseTest {

    @ParameterizedTest(name= "Проверка авторизации с некорректными данными: логин {0} и пароль {1}")
    @CsvSource({
            "locked_out_user, secret_sauce, 'Epic sadface: Sorry, this user has been locked out.'",
            "Standard_user, secret_sauce, 'Epic sadface: Username and password do not match any user in this service'",
            "standard_user, secretsauce, 'Epic sadface: Username and password do not match any user in this service'",
            "'', secret_sauce, 'Epic sadface: Username is required'",
            "standard_user, '', 'Epic sadface: Password is required'"
    })

    public void incorrectLogin(String username, String password, String expectedError) {
        loginPage.open();
        loginPage.login(username, password);

        assertTrue(loginPage.errorMsgVisible());
        assertEquals(loginPage.getErrorMsgText(), expectedError);
    }

    @Test
    @DisplayName("Проверка авторизации с корректными данными")
    public void correctLogin() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        assertEquals(productsPage.currentUrl(), "https://www.saucedemo.com/inventory.html");
        assertTrue(productsPage.currentUrl().contains("inventory.html"));

        assertTrue(productsPage.pageTitleVisible());
        assertEquals(productsPage.getTitleText(), "Products");

    }

    @Test
    @DisplayName("Провека добавления товара в корзину")
    public void addToCartSuccess() {
        loginPage.authorizeUser("standard_user", "secret_sauce");

        productsPage.addToCart();

        assertTrue(productsPage.badgeIsVisible());
        assertEquals(productsPage.badgeNumber(), "1");
    }
}
