package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ProductsTest extends BaseTest {
    private static final String COLOR_WHITE_RGBA = "rgba(255, 255, 255, 1)";
    private static final String COLOR_RED_RGBA = "rgba(226, 35, 26, 1)";
    private static final String COLOR_RED_RGB = "rgb(226, 35, 26)";
    List<String> productList =
            List.of("Sauce Labs Backpack", "Sauce Labs Bike Light",
                    "Test.allTheThings() T-Shirt (Red)");

    @BeforeEach
    public void loginUser() {
        loginPage.authorizeUser("standard_user", "secret_sauce");
    }

    @Test
    @DisplayName("Провека добавления одного товара в корзину")
    public void addOneProductToCart() {
        productsPage.addToCart(productList.get(0));

        assertTrue(productsPage.cartCounterIsVisible());
        assertEquals(productsPage.getCartCounterValue(), "1");
    }

    @Test
    @DisplayName("Провека добавления нескольких товаров в корзину")
    public void addMultipleProductsToCart() {
        productsPage.addMultipleToCart(productList);

        assertTrue(productsPage.cartCounterIsVisible());
        assertEquals(productsPage.getCartCounterValue(), String.valueOf(productList.size()));
    }

    @Test
    @DisplayName("Проверка цвета счетчика корзины")
    public void checkCartCounterColor() {
        productsPage.addToCart(productList.get(0));

        assertEquals(productsPage.getCartCounterColor("color"), COLOR_WHITE_RGBA);
        assertEquals(productsPage.getCartCounterColor("background-color"), COLOR_RED_RGBA);
    }

    @Test
    @DisplayName("Проверка изменения кнопки на Remove после добавления товара в корзину")
    public void addButtonChangesToRemove() {
        productsPage.addToCart(productList.get(0));

        assertTrue(productsPage.findAddToCartButton(productList.get(0)).isEmpty());
        assertTrue(productsPage.removeButtonIsVisible());
        assertEquals(productsPage.getRemoveButtonText(), "Remove");
    }

    @Test
    @DisplayName("Проверка цвета кнопки Remove")
    public void checkRemoveButtonColor() {
        productsPage.addToCart(productList.get(0));

        assertEquals(productsPage.getRemoveButtonColor("color"), COLOR_RED_RGBA);
        assertEquals(productsPage.getRemoveButtonColor("background-color"), COLOR_WHITE_RGBA);
        assertEquals(productsPage.getRemoveButtonColor("border"), "1px solid %s".formatted(COLOR_RED_RGB));
    }
}
