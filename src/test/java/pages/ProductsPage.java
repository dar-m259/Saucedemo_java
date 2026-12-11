package pages;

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

    public boolean pageTitleVisible() {
        wait.until((ExpectedConditions.visibilityOfElementLocated(title)));
        return driver.findElement(title).isDisplayed();
    }

    public String getTitleText() {
        return driver.findElement(title).getText();
    }

    public String currentUrl() {
        return driver.getCurrentUrl();
    }

    public void addToCart(String productName) {
        By addToCartButton = By.xpath(ADD_TO_CART.formatted(productName));
        driver.findElement(addToCartButton).click();
    }

    public void addMultipleToCart(List<String> productList) {
        for (String product : productList) {
            addToCart(product);
        }
    }

    public boolean cartCounterIsVisible() {
        return driver.findElement(badge).isDisplayed();
    }

    public String getCartCounterValue() {
        return driver.findElement(badge).getText();
    }

    public String getCartCounterColor(String color) {
        return driver.findElement(badge).getCssValue(color);
    }

    public List<WebElement> findAddToCartButton(String productName) {
        By addToCartButton = By.xpath(ADD_TO_CART.formatted(productName));
        return driver.findElements(addToCartButton);
    }

    public boolean removeButtonIsVisible() {
        return driver.findElement(removeButton).isDisplayed();
    }

    public String getRemoveButtonText() {
        return driver.findElement(removeButton).getText();
    }

    public String getRemoveButtonColor(String color) {
        return driver.findElement(removeButton).getCssValue(color);
    }

    public void clickCartIcon() {
        driver.findElement(cartIcon).click();
    }
}
