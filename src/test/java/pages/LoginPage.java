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
    public void open() {
        driver.get(BASE_URL);
    }

    @Step("Авторизовать пользователя под кредами: = {user.username}, {user.password}")
    public void login(User user) {
        driver.findElement(loginInput).sendKeys(user.getUsername());
        driver.findElement(passwordInput).sendKeys(user.getPassword());
        driver.findElement(submitBtn).click();
    }

    @Step("Проверить видимость сообщения об ошибке")
    public boolean errorMsgVisible() {
        return driver.findElement(error).isDisplayed();
    }

    @Step("Получить текст сообщения об ошибке")
    public String getErrorMsgText() {
        return driver.findElement(errorText).getText();
    }

    @Step("Открыть страницу и авторизовать пользователя под кредами: = {user.username}, {user.password}")
    public void authorizeUser(User user) {
        open();
        login(user);
    }
}
