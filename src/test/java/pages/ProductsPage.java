package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

/**
 * Страница с продуктами для авторизованного пользователя
 */

public class ProductsPage extends BasePage {
    private static final String ADD_TO_CART =
            "//*[text()='%s']//ancestor::div[@class='inventory_item']//child::button[text()='Add to cart']";
    private final By title = By.cssSelector(DATA_TEST_PATTERN.formatted("title"));
    private final By removeButton = By.id("remove-sauce-labs-backpack");
    private final By badge =
            By.cssSelector(DATA_TEST_PATTERN.formatted("shopping-cart-badge"));
    private final By cartIcon =
            By.cssSelector(DATA_TEST_PATTERN.formatted("shopping-cart-link"));

    public ProductsPage(WebDriver driver) {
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

    @Step("Получить url текущей страницы")
    public String currentUrl() {
        return driver.getCurrentUrl();
    }

    @Step("Добавить один товар в корзину")
    public void addToCart(String productName) {
        By addToCartButton = By.xpath(ADD_TO_CART.formatted(productName));
        driver.findElement(addToCartButton).click();
    }

    @Step("Добавить несколько товаров в корзину")
    public void addMultipleToCart(List<String> productList) {
        for (String product : productList) {
            addToCart(product);
        }
    }

    @Step("Проверить видимость счетчика корзины")
    public boolean cartCounterIsVisible() {
        return driver.findElement(badge).isDisplayed();
    }

    @Step("Получить цифру счетчика корзины")
    public String getCartCounterValue() {
        return driver.findElement(badge).getText();
    }

    @Step("Получить цвет счетчика корзины")
    public String getCartCounterColor(String color) {
        return driver.findElement(badge).getCssValue(color);
    }

    @Step("Найти кнопку Add to cart")
    public List<WebElement> findAddToCartButton(String productName) {
        By addToCartButton = By.xpath(ADD_TO_CART.formatted(productName));
        return driver.findElements(addToCartButton);
    }

    @Step("Проверить видимость кнопки Remove")
    public boolean removeButtonIsVisible() {
        return driver.findElement(removeButton).isDisplayed();
    }

    @Step("Получить текст кнопки Remove")
    public String getRemoveButtonText() {
        return driver.findElement(removeButton).getText();
    }

    @Step("Получить цвет кнопки Remove")
    public String getRemoveButtonColor(String color) {
        return driver.findElement(removeButton).getCssValue(color);
    }

    @Step("Кликнуть на иконку корзины")
    public void clickCartIcon() {
        driver.findElement(cartIcon).click();
    }
}
