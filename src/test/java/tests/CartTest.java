package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static enums.ButtonNaming.CHECKOUT_BUTTON;
import static enums.ElementColors.COLOR_GRAY_RGBA;
import static enums.ElementColors.COLOR_GREEN_RGBA;
import static enums.TitleNaming.CART;
import static enums.TitleNaming.CHECKOUT;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static user.UserFactory.standardUser;

@Epic("Страница корзины Your Cart")
@Feature("Проверка добавленных товаров и оформления заказа")
@Owner("Daria Momatyuk")
public class CartTest extends BaseTest {
    List<String> productList =
            List.of("Sauce Labs Backpack", "Sauce Labs Bike Light",
                    "Test.allTheThings() T-Shirt (Red)");

    @BeforeEach
    public void addProductsAndClickCart() {
        loginPage.authorizeUser(standardUser());
        productsPage.addMultipleToCart(productList);
        productsPage.clickCartIcon();
    }

    @Story("Продукты в корзине соответствуют добаввленным")
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Продукты в корзине соответствуют добаввленным")
    @Test
    public void productsAddedToCart() {
        assertTrue(cartPage.pageTitleVisible());
        assertEquals(CART.getDisplayName(), cartPage.getTitleText());
        assertEquals(productList, cartPage.getProductsNames());
    }

    @Story("Проверка оформления заказа")
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Проверка оформления заказа")
    @Description("Проверяется наличие кнопки Checkout и переход на страницу оформления заказа при клике по ней")
    @Test
    public void checkoutProductsSuccess () {
        assertTrue(cartPage.checkoutButtonIsVisible());

        cartPage.checkoutProducts();

        assertTrue(checkoutPage.pageTitleVisible());
        assertEquals(CHECKOUT.getDisplayName(), checkoutPage.getTitleText());
    }

    @Story("Проверка цвета кнопки Checkout")
    @Severity(SeverityLevel.MINOR)
    @DisplayName("Проверка цвета кнопки Checkout")
    @Test
    public void checkCheckoutButtonColor() {
        assertEquals(CHECKOUT_BUTTON.getButtonText(), cartPage.getCheckoutButtonText());
        assertEquals(COLOR_GRAY_RGBA.getColor(), cartPage.getCheckoutButtonColor("color"));
        assertEquals(COLOR_GREEN_RGBA.getColor(), cartPage.getCheckoutButtonColor("background-color"));
    }
}
