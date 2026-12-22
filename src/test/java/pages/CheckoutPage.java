package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

/**
 * Страница оформления заказа
 */

public class CheckoutPage extends BasePage {
    private final By title = By.cssSelector(DATA_TEST_PATTERN.formatted("title"));

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    @Step("Проверить видимость заголовка страницы")
    public boolean pageTitleVisible() {
        wait.until((ExpectedConditions.visibilityOfElementLocated(title)));
        return driver.findElement(title).isDisplayed();
    }

    @Step("Получить текст заголовка страницы")
    public String getTitleText() {
        return driver.findElement(title).getText();
    }
}
