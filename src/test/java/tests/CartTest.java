package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static enums.ButtonNaming.CHECKOUT_BUTTON;
import static enums.ElementColors.COLOR_GRAY_RGBA;
import static enums.ElementColors.COLOR_GREEN_RGBA;
import static enums.TitleNaming.CART;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static user.UserFactory.standardUser;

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

    @Test
    @DisplayName("Проверяется, что список продуктов в корзине соответствует добавленному")
    public void productsAddedToCart() {
        assertTrue(cartPage.pageTitleVisible());
        assertEquals(CART.getDisplayName(), cartPage.getTitleText());
        assertTrue(cartPage.getProductsNames().equals(productList));
    }

    @Test
    @DisplayName("Проверка цвета кнопки Checkout")
    public void checkCheckoutButtonColor() {
        assertTrue(cartPage.checkoutButtonIsVisible());
        assertEquals(cartPage.getCheckoutButtonText(), CHECKOUT_BUTTON.getButtonText());
        assertEquals(cartPage.getCheckoutButtonColor("color"), COLOR_GRAY_RGBA.getColor());
        assertEquals(cartPage.getCheckoutButtonColor("background-color"), COLOR_GREEN_RGBA.getColor());
    }
}
