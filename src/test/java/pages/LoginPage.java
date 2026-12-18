package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import user.User;

/**
 * Страница авторизации
 */

public class LoginPage extends BasePage {
    private final By loginInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By submitBtn = By.id("login-button");
    private final By error = By.cssSelector(".error-message-container");
    private final By errorText = By.xpath("//h3[@data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    @Step("Открыть страницу")
    public LoginPage open() {
        driver.get(BASE_URL);
        return this;
    }

    @Step("Ввести логин: {user.username}")
    public LoginPage setLoginInput(User user) {
        driver.findElement(loginInput).sendKeys(user.getUsername());
        return this;
    }

    @Step("Ввести пароль: {user.password}")
    public LoginPage setPasswordInput(User user) {
        driver.findElement(passwordInput).sendKeys(user.getPassword());
        return this;
    }

    @Step("Авторизовать пользователя")
    public ProductsPage login() {
        driver.findElement(submitBtn).click();
        return new ProductsPage(driver);
    }

    @Step("Проверить видимость сообщения об ошибке")
    public boolean errorMsgVisible() {
        return driver.findElement(error).isDisplayed();
    }

    @Step("Получить текст сообщения об ошибке")
    public String getErrorMsgText() {
        return driver.findElement(errorText).getText();
    }
}
