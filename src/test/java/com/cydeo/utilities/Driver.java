package com.cydeo.utilities;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class Driver {

    // ThreadLocal pool to achieve thread-safe driver management for parallel execution
    private static final ThreadLocal<WebDriver> driverPool = new ThreadLocal<>();

    // Private constructor to prevent instantiation of this utility class
    private Driver() {}

    public static WebDriver getDriver() {
        if (driverPool.get() == null) {
            // Read browser from configuration (which prioritized environment variables first)
            String browserName = ConfigurationReader.getProperty("browser");
            if (browserName == null) {
                browserName = "chrome";
            }
            browserName = browserName.trim().toLowerCase();

            switch (browserName) {
                case "chrome":
                    ChromeOptions chromeOptions = new ChromeOptions();
                    chromeOptions.addArguments("--start-maximized");
                    chromeOptions.addArguments("--remote-allow-origins=*");
                    driverPool.set(new ChromeDriver(chromeOptions));
                    break;
                case "chrome-headless":
                    ChromeOptions headlessChromeOptions = new ChromeOptions();
                    headlessChromeOptions.addArguments("--headless=new");
                    headlessChromeOptions.addArguments("--window-size=1920,1080");
                    headlessChromeOptions.addArguments("--no-sandbox");
                    headlessChromeOptions.addArguments("--disable-dev-shm-usage");
                    headlessChromeOptions.addArguments("--remote-allow-origins=*");
                    driverPool.set(new ChromeDriver(headlessChromeOptions));
                    break;
                case "firefox":
                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    driverPool.set(new FirefoxDriver(firefoxOptions));
                    break;
                case "firefox-headless":
                    FirefoxOptions headlessFirefoxOptions = new FirefoxOptions();
                    headlessFirefoxOptions.addArguments("-headless");
                    driverPool.set(new FirefoxDriver(headlessFirefoxOptions));
                    break;
                case "edge":
                    EdgeOptions edgeOptions = new EdgeOptions();
                    edgeOptions.addArguments("--start-maximized");
                    driverPool.set(new EdgeDriver(edgeOptions));
                    break;
                default:
                    throw new RuntimeException("Unsupported browser specified: " + browserName);
            }
        }
        return driverPool.get();
    }

    public static void closeDriver() {
        if (driverPool.get() != null) {
            driverPool.get().quit();
            driverPool.remove();
        }
    }
}
