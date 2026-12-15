package tests;

import enums.ErrorMsg;
import io.qameta.allure.*;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import utils.PropertyReader;

import static enums.TitleNaming.PRODUCTS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static user.UserFactory.standardUser;

@Epic("Страница авторизации")
@Feature("Авторизация")
@Owner("Daria Momatyuk")
public class LoginTest extends BaseTest {
    @Story("Проверка авторизации с некорректными данными")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Проверка авторизации с некорректными данными: " +
            "заблокированный пользователь, неправильные логин или пароль, пустое поле логин или пароль")
    @ParameterizedTest(name = "Проверка авторизации с некорректными данными: логин {0} и пароль {1}")
    @EnumSource(ErrorMsg.class)
    public void incorrectLogin(ErrorMsg error) {
        loginPage.open();
        loginPage.login(error.getUser());

        assertTrue(loginPage.errorMsgVisible());
        assertEquals(error.getErrorMessage(), loginPage.getErrorMsgText());
    }

    @Story("Проверка авторизации с корректными данными")
    @Test
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Проверка авторизации с корректными данными")
    public void correctLogin() {
        loginPage.open();
        loginPage.login(standardUser());

        assertEquals(PropertyReader.getProperty("saucedemo.urlInventory"), productsPage.currentUrl());
        assertTrue(productsPage.currentUrl().contains(PropertyReader.getProperty("saucedemo.urlInventoryPart")));

        assertTrue(productsPage.pageTitleVisible());
        assertEquals(PRODUCTS.getDisplayName(), productsPage.getTitleText());

    }
}
