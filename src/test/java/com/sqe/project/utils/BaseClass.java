/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class BaseClass {
    
    public static WebDriver driver;

    public static void setUpDriver() {
        if (driver == null) {
            // WebDriverManager is no longer needed in Selenium 4.16+
            driver = new ChromeDriver();
            
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            // Increased timeout to 60s for slow sites like automationexercise.com
            driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
        }
    }

    public static void tearDownDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
