/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import java.util.Iterator;
import java.util.Set;

public class WindowsPage {
    WebDriver driver;

    // --- Locators ---
    By switchToMenu = By.xpath("//a[contains(text(),'SwitchTo')]");
    By windowsLink  = By.xpath("//a[contains(text(),'Windows')]");
    
    // The specific 'click' button inside the "Open New Tabbed Windows" section
    By clickButton = By.xpath("//a/button[contains(text(),'click')]");
    
    // Header on the new page (Selenium.dev) to verify we switched correctly
    By seleniumHeader = By.tagName("h1"); 

    public WindowsPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToWindowsPage() {
        WebElement menu = driver.findElement(switchToMenu);
        Actions action = new Actions(driver);
        action.moveToElement(menu).perform();
        
        try { Thread.sleep(500); } catch (Exception e) {}
        
        driver.findElement(windowsLink).click();
    }

    public void clickNewTabButton() {
        driver.findElement(clickButton).click();
    }

    // --- CORE LOGIC: Switching Windows ---
    public String switchToNewWindow() {
        // 1. Get the handle (ID) of the main window so we can come back later
        String mainWindowHandle = driver.getWindowHandle();
        
        // 2. Get all open handles (should be 2 now: Main + New Tab)
        Set<String> allWindowHandles = driver.getWindowHandles();
        Iterator<String> iterator = allWindowHandles.iterator();

        while (iterator.hasNext()) {
            String childWindow = iterator.next();
            
            // If this ID is NOT the main window, it must be the new tab
            if (!mainWindowHandle.equalsIgnoreCase(childWindow)) {
                // Switch to it!
                driver.switchTo().window(childWindow);
            }
        }
        return mainWindowHandle; // Return the ID of the main window so we can save it
    }

    public String getCurrentPageTitle() {
        return driver.getTitle();
    }

    public void closeCurrentAndSwitchBack(String parentWindowID) {
        driver.close(); // Closes ONLY the current tab (Child)
        driver.switchTo().window(parentWindowID); // Focus back to Main
    }
}

