package tests;

import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static enums.ButtonNaming.REMOVE_BUTTON;
import static enums.ElementColors.*;
import static user.UserFactory.standardUser;

@Epic("Страница товаров Products")
@Feature("Добавление товаров в корзину")
@Owner("Daria Momatyuk")
public class ProductsTest extends BaseTest {
    SoftAssertions softly = new SoftAssertions();
    List<String> productList =
            List.of("Sauce Labs Backpack", "Sauce Labs Bike Light",
                    "Test.allTheThings() T-Shirt (Red)");

    @BeforeEach
    public void loginUser() {
        loginPage.open()
                .setLoginInput(standardUser())
                .setPasswordInput(standardUser())
                .login();
    }

    @Story("Проверка добавления одного товара в корзину")
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Проверка добавления одного товара в корзину")
    @Test
    public void addOneProductToCart() {
        productsPage.addToCart(productList.get(0));

        softly.assertThat(productsPage.cartCounterIsVisible()).isTrue();
        softly.assertThat(productsPage.getCartCounterValue()).isEqualTo("1");
        softly.assertAll();
    }

    @Story("Проверка добавления нескольких товаров в корзину")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Проверка добавления нескольких товаров в корзину")
    @Test
    public void addMultipleProductsToCart() {
        productsPage.addMultipleToCart(productList);

        softly.assertThat(productsPage.cartCounterIsVisible()).isTrue();
        softly.assertThat(productsPage.getCartCounterValue()).isEqualTo(String.valueOf(productList.size()));
        softly.assertAll();
    }

    @Story("Проверка цвета счетчика корзины")
    @Severity(SeverityLevel.MINOR)
    @DisplayName("Проверка цвета счетчика корзины")
    @Test
    public void checkCartCounterColor() {
        productsPage.addToCart(productList.get(0));

        softly.assertThat(productsPage.getCartCounterColor("color")).isEqualTo(COLOR_WHITE_RGBA.getColor());
        softly.assertThat(productsPage.getCartCounterColor("background-color")).isEqualTo(COLOR_RED_RGBA.getColor());
        softly.assertAll();
    }

    @Story("Проверка изменения кнопки Add to cart на Remove")
    @Severity(SeverityLevel.CRITICAL)
    @DisplayName("Проверка изменения кнопки Add to cart на Remove")
    @Description("Проверяет изменение кнопки Add to cart на Remove после добавления товара в корзину")
    @Test
    public void addButtonChangesToRemove() {
        productsPage.addToCart(productList.get(0));

        softly.assertThat(productsPage.findAddToCartButton(productList.get(0)).isEmpty()).isTrue();
        softly.assertThat(productsPage.removeButtonIsVisible()).isTrue();
        softly.assertThat(productsPage.getRemoveButtonText()).isEqualTo(REMOVE_BUTTON.getButtonText());
        softly.assertAll();
    }

    @Story("Проверка цвета кнопки Remove")
    @Severity(SeverityLevel.MINOR)
    @DisplayName("Проверка цвета кнопки Remove")
    @Test
    public void checkRemoveButtonColor() {
        productsPage.addToCart(productList.get(0));

        softly.assertThat(productsPage.getRemoveButtonColor("color")).isEqualTo(COLOR_RED_RGBA.getColor());
        softly.assertThat(productsPage.getRemoveButtonColor("background-color")).isEqualTo(COLOR_WHITE_RGBA.getColor());
        softly.assertThat(productsPage.getRemoveButtonColor("border"))
                .isEqualTo("1px solid %s".formatted(COLOR_RED_RGB.getColor()));
        softly.assertAll();
    }
}
