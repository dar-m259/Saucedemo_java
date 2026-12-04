package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CartTest extends BaseTest {
    private static final String COLOR_GRAY_RGBA = "rgba(19, 35, 34, 1)";
    private static final String COLOR_GREEN_RGBA = "rgba(61, 220, 145, 1)";
    List<String> productList =
            List.of("Sauce Labs Backpack", "Sauce Labs Bike Light",
                    "Test.allTheThings() T-Shirt (Red)");

    @BeforeEach
    public void addProductsAndClickCart() {
        loginPage.authorizeUser("standard_user", "secret_sauce");
        productsPage.addMultipleToCart(productList);
        productsPage.clickCartIcon();
    }

    @Test
    @DisplayName("Проверяется, что список продуктов в корзине соответствует добавленному")
    public void productsAddedToCart() {
        assertTrue(cartPage.getProductsNames().equals(productList));
    }

    @Test
    @DisplayName("Проверка цвета кнопки Checkout")
    public void checkCheckoutButtonColor() {
        assertTrue(cartPage.checkoutButtonIsVisible());
        assertEquals(cartPage.getCheckoutButtonColor("color"), COLOR_GRAY_RGBA);
        assertEquals(cartPage.getCheckoutButtonColor("background-color"), COLOR_GREEN_RGBA);
    }
}
