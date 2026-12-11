package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum ElementColors {
    COLOR_WHITE_RGBA("rgba(255, 255, 255, 1)"),
    COLOR_RED_RGBA("rgba(226, 35, 26, 1)"),
    COLOR_RED_RGB("rgb(226, 35, 26)"),
    COLOR_GRAY_RGBA("rgba(19, 35, 34, 1)"),
    COLOR_GREEN_RGBA("rgba(61, 220, 145, 1)");

    private final String color;
}
