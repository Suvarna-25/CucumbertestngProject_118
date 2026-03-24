package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
// import org.openqa.selenium.firefox.FirefoxDriver; // if needed

import java.time.Duration;

public class Driverfactory {

    // ThreadLocal ensures each thread gets its own driver (parallel execution safe)
    private static ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    /**
     * Initialize driver based on browser type
     */
    public static WebDriver initDriver(String browser) {

        if (browser.equalsIgnoreCase("chrome")) {

            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");  // open browser in maximized mode

            tlDriver.set(new ChromeDriver(options));
            // Set driver instance to ThreadLocal

        }
        // Example for future scalability
        /*
        else if (browser.equalsIgnoreCase("firefox")) {
            tlDriver.set(new FirefoxDriver());
        }
        */
        else {
            throw new RuntimeException("Browser not supported: " + browser);
        }

        // Apply common settings
        getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        getDriver().manage().deleteAllCookies();

        return getDriver();
    }

    /**
     * Get driver instance
     */
    public static WebDriver getDriver() {
        return tlDriver.get();  // returns driver for current thread
    }

    /**
     * Quit driver
     */
    public static void quitDriver() {
        if (tlDriver.get() != null) {
            tlDriver.get().quit();   // close browser
            tlDriver.remove();       // remove from memory
        }
    }
}