package tests;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.net.URL;

public class BaseTest {

    // Protected driver instance accessible to child test classes
    protected AndroidDriver androidDriver;

    /**
     * Initializes Appium driver and launches the Calculator application
     */
    @BeforeClass
    public void initializeDriver() throws Exception {

        // Desired capabilities configuration
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("platformName", "Android");
        capabilities.setCapability("deviceName", "emulator-5554");
        capabilities.setCapability("automationName", "UiAutomator2");

        // Application-specific capabilities
        capabilities.setCapability("appPackage", "com.motorola.cn.calculator");
        capabilities.setCapability("appActivity", "com.motorola.cn.calculator.Calculator");

        // Prevent app reset between sessions
        capabilities.setCapability("noReset", true);

        // Create AndroidDriver instance
        androidDriver = new AndroidDriver(
                new URL("http://127.0.0.1:4723"),
                capabilities
        );

        System.out.println("Calculator application launched successfully.");
