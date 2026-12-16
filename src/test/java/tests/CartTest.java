package tests;

import io.qameta.allure.*;
import org.assertj.core.api.SoftAssertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static enums.ButtonNaming.CHECKOUT_BUTTON;
import static enums.ElementColors.COLOR_GRAY_RGBA;
import static enums.ElementColors.COLOR_GREEN_RGBA;
import static enums.TitleNaming.CART;
import static enums.TitleNaming.CHECKOUT;
import static user.UserFactory.standardUser;

@Epic("Страница корзины Your Cart")
@Feature("Проверка добавленных товаров и оформления заказа")
@Owner("Daria Momatyuk")
public class CartTest extends BaseTest {
    SoftAssertions softly = new SoftAssertions();
    List<String> productList =
            List.of("Sauce Labs Backpack", "Sauce Labs Bike Light",
                    "Test.allTheThings() T-Shirt (Red)");

    @BeforeEach
    public void addProductsAndClickCart() {
        loginPage.open()
                .setLoginInput(standardUser())
                .setPasswordInput(standardUser())
                .login()
                .addMultipleToCart(productList);
        productsPage.clickCartIcon();
    }

    @Story("Продукты в корзине соответствуют добаввленным")
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Продукты в корзине соответствуют добаввленным")
    @Test
    public void productsAddedToCart() {
        softly.assertThat(cartPage.pageTitleVisible()).isTrue();
        softly.assertThat(cartPage.getTitleText()).isEqualTo(CART.getDisplayName());
        softly.assertThat(cartPage.getProductsNames()).isEqualTo(productList);
        softly.assertAll();
    }

    @Story("Проверка оформления заказа")
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Проверка оформления заказа")
    @Description("Проверяется наличие кнопки Checkout и переход на страницу оформления заказа при клике по ней")
    @Test
    public void checkoutProductsSuccess () {
        softly.assertThat(cartPage.checkoutButtonIsVisible()).isTrue();

        cartPage.checkoutProducts();

        softly.assertThat(checkoutPage.pageTitleVisible()).isTrue();
        softly.assertThat(checkoutPage.getTitleText()).isEqualTo(CHECKOUT.getDisplayName());
        softly.assertAll();
    }

    @Story("Проверка цвета кнопки Checkout")
    @Severity(SeverityLevel.MINOR)
    @DisplayName("Проверка цвета кнопки Checkout")
    @Test
    public void checkCheckoutButtonColor() {
        softly.assertThat(cartPage.getCheckoutButtonText()).isEqualTo(CHECKOUT_BUTTON.getButtonText());
        softly.assertThat(cartPage.getCheckoutButtonColor("color")).isEqualTo(COLOR_GRAY_RGBA.getColor());
        softly.assertThat(cartPage.getCheckoutButtonColor("background-color")).isEqualTo(COLOR_GREEN_RGBA.getColor());
        softly.assertAll();
    }
}
