package pages;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class CalculatorPage {

    // Driver instance used to interact with the Android application
    private final AndroidDriver androidDriver;

    // Constructor to initialize the driver
    public CalculatorPage(AndroidDriver androidDriver) {
        this.androidDriver = androidDriver;
    }

    /**
     * Returns a digit button element dynamically based on the number provided.
     * Example: getDigit(1), getDigit(2), etc.
     */
    public WebElement getDigit(int digitValue) {
        return androidDriver.findElement(By.id(Locators.DIGIT + digitValue));
    }

    // Returns the plus (+) operation button
    public WebElement getPlusButton() {
        return androidDriver.findElement(By.id(Locators.PLUS));
    }

    // Returns the minus (-) operation button
    public WebElement getMinusButton() {
        return androidDriver.findElement(By.id(Locators.MINUS));
    }

    // Returns the multiplication (*) operation button
    public WebElement getMultiplyButton() {
        return androidDriver.findElement(By.id(Locators.MULTIPLY));
    }

    // Returns the division (÷) operation button
    public WebElement getDivideButton() {
        return androidDriver.findElement(By.id(Locators.DIVIDE));
    }

    // Returns the equals (=) button
    public WebElement getEqualsButton() {
        return androidDriver.findElement(By.id(Locators.EQUALS));
    }

    // Returns the calculator result display element
    public WebElement getResultText() {
        return androidDriver.findElement(By.id(Locators.RESULT));
    }
}
