package com.ecommerce.base;

import com.ecommerce.utilities.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.URL;

public class DriverFactory {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    // Get current driver
    public static WebDriver getDriver() {
        return driver.get();
    }

    // Initialize driver based on execution mode
    public static void initDriver() {
        try {
            ConfigReader prop = new ConfigReader(); // Reads config.properties
            String execution = prop.getProperty("execution").toLowerCase();
            String browser = prop.getProperty("browser").toLowerCase();

            switch (execution) {
                case "local":
                    initLocalDriver(browser);
                    break;

                case "grid":
                    initGridDriver(browser, prop.getProperty("grid.url"));
                    break;

                case "browserstack":
                    initBrowserStackDriver(browser, prop);
                    break;

                default:
                    throw new RuntimeException("Unknown execution mode: " + execution);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ----------------------------
    // Local Browser Initialization
    // ----------------------------
    private static void initLocalDriver(String browser) {
        switch (browser) {
            case "chrome":
                driver.set(new ChromeDriver());
                break;
            case "safari":
                driver.set(new SafariDriver());
                break;
            default:
                throw new RuntimeException("Unsupported local browser: " + browser);
        }
        getDriver().manage().window().maximize();
    }

    // ----------------------------
    // Selenium Grid Initialization
    // ----------------------------
    private static void initGridDriver(String browser, String gridUrl) {
        try {
            DesiredCapabilities caps = new DesiredCapabilities();
            caps.setBrowserName(browser);
            driver.set(new RemoteWebDriver(new URL(gridUrl + "/wd/hub"), caps));
            getDriver().manage().window().maximize();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ----------------------------
    // BrowserStack Initialization
    // ----------------------------
    private static void initBrowserStackDriver(String browser, ConfigReader prop) {
        try {
            DesiredCapabilities caps = new DesiredCapabilities();
            caps.setCapability("browser", browser);
            caps.setCapability("browser_version", prop.getProperty("browserstack.browser_version"));
            caps.setCapability("os", prop.getProperty("browserstack.os"));
            caps.setCapability("os_version", prop.getProperty("browserstack.os_version"));
            caps.setCapability("resolution", prop.getProperty("browserstack.resolution"));
            caps.setCapability("build", prop.getProperty("browserstack.build"));
            caps.setCapability("name", prop.getProperty("browserstack.name"));

            String bsUrl = "https://" + prop.getProperty("browserstack.username") + ":"
                    + prop.getProperty("browserstack.key") + "@hub.browserstack.com/wd/hub";

            driver.set(new RemoteWebDriver(new URL(bsUrl), caps));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Quit driver
    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}
