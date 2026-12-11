package tests;

import enums.ErrorMsg;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import utils.PropertyReader;

import static enums.TitleNaming.PRODUCTS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static user.UserFactory.standardUser;

public class LoginTest extends BaseTest {

    @ParameterizedTest(name = "Проверка авторизации с некорректными данными: логин {0} и пароль {1}")
    @EnumSource(ErrorMsg.class)
    public void incorrectLogin(ErrorMsg error) {
        loginPage.open();
        loginPage.login(error.getUser());

        assertTrue(loginPage.errorMsgVisible());
        assertEquals(loginPage.getErrorMsgText(), error.getErrorMessage());
    }

    @Test
    @DisplayName("Проверка авторизации с корректными данными")
    public void correctLogin() {
        loginPage.open();
        loginPage.login(standardUser());

        assertEquals(productsPage.currentUrl(), PropertyReader.getProperty("saucedemo.urlInventory"));
        assertTrue(productsPage.currentUrl().contains(PropertyReader.getProperty("saucedemo.urlInventoryPart")));

        assertTrue(productsPage.pageTitleVisible());
        assertEquals(PRODUCTS.getDisplayName(), productsPage.getTitleText());

    }
}
