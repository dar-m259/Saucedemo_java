package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Страница с продуктами для авторизованного пользователя */

public class ProductsPage extends BasePage {
    private final By title = By.cssSelector(DATA_TEST_PATTERN.formatted("title"));
    private final By addToCartButton = By.id("add-to-cart-sauce-labs-backpack");
    private final By badge = By.cssSelector(DATA_TEST_PATTERN.formatted("shopping-cart-badge"));

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public boolean pageTitleVisible() {
        return driver.findElement(title).isDisplayed();
    }

    public String getTitleText() {
        return driver.findElement(title).getText();
    }

    public String currentUrl() {
        return  driver.getCurrentUrl();
    }

    public void addToCart() {
        driver.findElement(addToCartButton).click();
    }

    public boolean badgeIsVisible() {
        return driver.findElement(badge).isDisplayed();
    }

    public String getBadgeCounterNumber() {
        return driver.findElement(badge).getText();
    }
}
