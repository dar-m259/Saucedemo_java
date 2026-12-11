package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ButtonNaming {
    REMOVE_BUTTON("Remove"),
    CHECKOUT_BUTTON("Checkout");

    private final String buttonText;
}
