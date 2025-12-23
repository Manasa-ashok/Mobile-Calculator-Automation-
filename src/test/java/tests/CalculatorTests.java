package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CalculatorPage;

public class CalculatorTests extends BaseTest {

    /**
     * Verifies addition operation: 7 + 3 = 10
     */
    @Test
    public void testAddition() throws InterruptedException {

        CalculatorPage calculatorPage = new CalculatorPage(androidDriver);

        calculatorPage.getDigit(7).click();
        calculatorPage.getPlusButton().click();
        calculatorPage.getDigit(3).click();
        calculatorPage.getEqualsButton().click();

        Thread.sleep(1000); // wait for result to update

        String resultValue = calculatorPage.getResultText().getText();
        System.out.println("Addition Result: " + resultValue);

        Assert.assertEquals(resultValue.trim(), "10", "Addition FAILED!");
    }

    /**
     * Verifies subtraction operation: 10 - 4 = 6
     */
    @Test
    public void testSubtraction() throws InterruptedException {

        CalculatorPage calculatorPage = new CalculatorPage(androidDriver);

        calculatorPage.getDigit(1).click();
        calculatorPage.getDigit(0).click();
        calculatorPage.getMinusButton().click();
        calculatorPage.getDigit(4).click();
        calculatorPage.getEqualsButton().click();

        Thread.sleep(1000);

        String resultValue = calculatorPage.getResultText().getText();
        System.out.println("Subtraction Result: " + resultValue);

        Assert.assertEquals(resultValue.trim(), "6", "Subtraction FAILED!");
    }

    /**
     * Verifies multiplication operation: 5 * 6 = 30
     */
    @Test
    public void testMultiplication() throws InterruptedException {

        CalculatorPage calculatorPage = new CalculatorPage(androidDriver);

        calculatorPage.getDigit(5).click();
        calculatorPage.getMultiplyButton().click();
        calculatorPage.getDigit(6).click();
        calculatorPage.getEqualsButton().click();

        Thread.sleep(1000);

        String resultValue = calculatorPage.getResultText().getText();
        System.out.println("Multiplication Result: " + resultValue);

        Assert.assertEquals(resultValue.trim(), "30", "Multiplication FAILED!");
    }

    /**
     * Verifies division operation: 20 / 4 = 5
     */
    @Test
    public void testDivision() throws InterruptedException {

        CalculatorPage calculatorPage = new CalculatorPage(androidDriver);

        calculatorPage.getDigit(2).click();
        calculatorPage.getDigit(0).click();
        calculatorPage.getDivideButton().click();
        calculatorPage.getDigit(4).click();
        calculatorPage.getEqualsButton().click();

        Thread.sleep(1000);

        String resultValue = calculatorPage.getResultText().getText();
        System.out.println("Division Result: " + resultValue);

        Assert.assertEquals(resultValue.trim(), "5", "Division FAILED!");
    }
}
