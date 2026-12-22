package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

/**
 * Страница корзины
 */

public class CartPage extends BasePage {
    private final By title = By.cssSelector(DATA_TEST_PATTERN.formatted("title"));
    private final By products = By.cssSelector(".inventory_item_name");
    private final By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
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

    @Step("Получить список названий продуктов")
    public ArrayList<String> getProductsNames() {
        List<WebElement> allProducts = driver.findElements(products);
        ArrayList<String> names = new ArrayList<>();
        for (WebElement product : allProducts) {
            names.add(product.getText());
        }
        return names;
    }

    @Step("Проверить видимость кнопки Checkout")
    public boolean checkoutButtonIsVisible() {
        return driver.findElement(checkoutButton).isDisplayed();
    }

    @Step("Нажать кнопку Checkout")
    public void checkoutProducts() {
        driver.findElement(checkoutButton).click();
    }

    @Step("Получить текст кнопки Checkout")
    public String getCheckoutButtonText() {
        return driver.findElement(checkoutButton).getText();
    }

    @Step("Получить цвет кнопки Checkout")
    public String getCheckoutButtonColor(String color) {
        return driver.findElement(checkoutButton).getCssValue(color);
    }
}
