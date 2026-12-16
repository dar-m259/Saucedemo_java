package tests;

import enums.ErrorMsg;
import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import utils.PropertyReader;

import static enums.TitleNaming.PRODUCTS;
import static user.UserFactory.standardUser;

@Epic("Страница авторизации")
@Feature("Авторизация")
@Owner("Daria Momatyuk")
public class LoginTest extends BaseTest {
    SoftAssertions softly = new SoftAssertions();

    @Story("Проверка авторизации с некорректными данными")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Проверка авторизации с некорректными данными: " +
            "заблокированный пользователь, неправильные логин или пароль, пустое поле логин или пароль")
    @ParameterizedTest(name = "Проверка авторизации с некорректными данными: логин {0} и пароль {1}")
    @EnumSource(ErrorMsg.class)
    public void incorrectLogin(ErrorMsg error) {
        loginPage.open()
                .setLoginInput(error.getUser())
                .setPasswordInput(error.getUser())
                .login();

        softly.assertThat(loginPage.errorMsgVisible()).isTrue();
        softly.assertThat(loginPage.getErrorMsgText()).isEqualTo(error.getErrorMessage());
        softly.assertAll();
    }

    @Story("Проверка авторизации с корректными данными")
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Проверка авторизации с корректными данными")
    @Test
    public void correctLogin() {
        loginPage.open()
                .setLoginInput(standardUser())
                .setPasswordInput(standardUser())
                .login();

        softly.assertThat(productsPage.currentUrl()).isEqualTo(PropertyReader.getProperty("saucedemo.urlInventory"));
        softly.assertThat(productsPage.currentUrl().contains(PropertyReader.getProperty("saucedemo.urlInventoryPart")))
                .isTrue();

        softly.assertThat(productsPage.pageTitleVisible()).isTrue();
        softly.assertThat(productsPage.getTitleText()).isEqualTo(PRODUCTS.getDisplayName());
        softly.assertAll();
    }
}
