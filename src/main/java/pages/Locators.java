package pages;

public class Locators {

    // Base locator for all digit buttons (0–9)
    // Usage example: DIGIT_BASE + 1 → digit_1
    public static final String DIGIT_BASE = "com.motorola.cn.calculator:id/digit_";

    // Locator for addition (+) operation button
    public static final String ADD_BUTTON = "com.motorola.cn.calculator:id/op_add";

    // Locator for subtraction (-) operation button
    public static final String SUBTRACT_BUTTON = "com.motorola.cn.calculator:id/op_sub";

    // Locator for multiplication (*) operation button
    public static final String MULTIPLY_BUTTON = "com.motorola.cn.calculator:id/op_mul";

    // Locator for division (÷) operation button
    public static final String DIVIDE_BUTTON = "com.motorola.cn.calculator:id/op_div";

    // Locator for equals (=) button
    public static final String EQUALS_BUTTON = "com.motorola.cn.calculator:id/eq";

    // Locator for result / formula display field
    public static final String RESULT_TEXT = "com.motorola.cn.calculator:id/formula_or_result";
}
