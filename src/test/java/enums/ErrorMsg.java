package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import user.User;

import static user.UserFactory.*;

@AllArgsConstructor
@Getter
public enum ErrorMsg {
    LOCKED_OUT(lockedOutUser(),
            "Epic sadface: Sorry, this user has been locked out."),
    WRONG_USERNAME(withWrongUsername(),
            "Epic sadface: Username and password do not match any user in this service"),
    WRONG_PASSWORD(withWrongPassword(),
            "Epic sadface: Username and password do not match any user in this service"),
    EMPTY_USERNAME(withEmptyUsername(),
            "Epic sadface: Username is required"),
    EMPTY_PASSWORD(withEmptyPassword(),
            "Epic sadface: Password is required");

    private final User user;
    private final String errorMessage;
}
