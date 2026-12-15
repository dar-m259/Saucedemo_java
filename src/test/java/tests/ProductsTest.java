package tests;

import io.qameta.allure.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static enums.ButtonNaming.REMOVE_BUTTON;
import static enums.ElementColors.*;
import static org.junit.jupiter.api.Assertions.*;
import static user.UserFactory.standardUser;

@Epic("Страница товаров Products")
@Feature("Добавление товаров в корзину")
@Owner("Daria Momatyuk")
public class ProductsTest extends BaseTest {
    List<String> productList =
            List.of("Sauce Labs Backpack", "Sauce Labs Bike Light",
                    "Test.allTheThings() T-Shirt (Red)");

    @BeforeEach
    public void loginUser() {
        loginPage.authorizeUser(standardUser());
    }

    @Story("Проверка добавления одного товара в корзину")
    @Test
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Проверка добавления одного товара в корзину")
    public void addOneProductToCart() {
        productsPage.addToCart(productList.get(0));

        assertTrue(productsPage.cartCounterIsVisible());
        assertEquals("1", productsPage.getCartCounterValue());
    }

    @Story("Проверка добавления нескольких товаров в корзину")
    @Test
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Проверка добавления нескольких товаров в корзину")
    public void addMultipleProductsToCart() {
        productsPage.addMultipleToCart(productList);

        assertTrue(productsPage.cartCounterIsVisible());
        assertEquals(String.valueOf(productList.size()), productsPage.getCartCounterValue());
    }

    @Story("Проверка цвета счетчика корзины")
    @Test
    @Severity(SeverityLevel.MINOR)
    @DisplayName("Проверка цвета счетчика корзины")
    public void checkCartCounterColor() {
        productsPage.addToCart(productList.get(0));

        assertEquals(COLOR_WHITE_RGBA.getColor(), productsPage.getCartCounterColor("color"));
        assertEquals(COLOR_RED_RGBA.getColor(), productsPage.getCartCounterColor("background-color"));
    }

    @Story("Проверка изменения кнопки Add to cart на Remove")
    @Test
    @Description("Проверяет изменение кнопки Add to cart на Remove после добавления товара в корзину")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Проверка изменения кнопки Add to cart на Remove")
    public void addButtonChangesToRemove() {
        productsPage.addToCart(productList.get(0));

        assertTrue(productsPage.findAddToCartButton(productList.get(0)).isEmpty());
        assertTrue(productsPage.removeButtonIsVisible());
        assertEquals(REMOVE_BUTTON.getButtonText(), productsPage.getRemoveButtonText());
    }

    @Story("Проверка цвета кнопки Remove")
    @Test
    @Severity(SeverityLevel.MINOR)
    @DisplayName("Проверка цвета кнопки Remove")
    public void checkRemoveButtonColor() {
        productsPage.addToCart(productList.get(0));

        assertEquals(COLOR_RED_RGBA.getColor(), productsPage.getRemoveButtonColor("color"));
        assertEquals(COLOR_WHITE_RGBA.getColor(), productsPage.getRemoveButtonColor("background-color"));
        assertEquals("1px solid %s".formatted(COLOR_RED_RGB.getColor()), productsPage.getRemoveButtonColor("border"));
    }
}
