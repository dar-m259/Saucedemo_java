package user;

import utils.PropertyReader;

public class UserFactory {
    public static User standardUser() {
        return new User(
                PropertyReader.getProperty("saucedemo.standardUser"),
                PropertyReader.getProperty("saucedemo.password")
        );
    }

    public static User lockedOutUser() {
        return new User(
                PropertyReader.getProperty("saucedemo.lockedOutUser"),
                PropertyReader.getProperty("saucedemo.password")
        );
    }

    public static User withWrongUsername() {
        return new User(
                PropertyReader.getProperty("saucedemo.wrongUsername"),
                PropertyReader.getProperty("saucedemo.password")
        );
    }

    public static User withWrongPassword() {
        return new User(
                PropertyReader.getProperty("saucedemo.standardUser"),
                PropertyReader.getProperty("saucedemo.wrongPassword")
        );
    }

    public static User withEmptyUsername() {
        return new User(
                PropertyReader.getProperty("saucedemo.emptyUsername"),
                PropertyReader.getProperty("saucedemo.password")
        );
    }

    public static User withEmptyPassword() {
        return new User(
                PropertyReader.getProperty("saucedemo.standardUser"),
                PropertyReader.getProperty("saucedemo.emptyPassword")
        );
    }
}
