package tests;

import io.qameta.allure.Step;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductsPage;
import utils.AllureScreenshotExtension;

import java.time.Duration;

@ExtendWith(AllureScreenshotExtension.class)
public class BaseTest {
    private static final ThreadLocal<WebDriver> DRIVER =
            new ThreadLocal<>();
    protected LoginPage loginPage;
    protected ProductsPage productsPage;
    protected CartPage cartPage;
    protected CheckoutPage checkoutPage;

    SoftAssertions softly = new SoftAssertions();

    @Step("Открыть страницу в браузере")
    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("start-maximized");
        options.addArguments("headless");
        options.addArguments("guest");

        WebDriver driver = new ChromeDriver(options);
        DRIVER.set(driver);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(4));
        loginPage = new LoginPage(driver);
        productsPage = new ProductsPage(driver);
        cartPage = new CartPage(driver);
        checkoutPage = new CheckoutPage(driver);
    }

    public WebDriver getDriver() {
        return DRIVER.get();
    }

    @Step("Закрыть браузер")
    @AfterEach
    public void tearDown() {
        WebDriver driver = DRIVER.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }
}
