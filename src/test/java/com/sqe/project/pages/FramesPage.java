/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class FramesPage {
    WebDriver driver;

    // --- Menu Locators ---
    By switchToMenu = By.xpath("//a[contains(text(),'SwitchTo')]");
    By framesLink   = By.xpath("//a[contains(text(),'Frames')]");

    // --- Iframe Locators ---
    // The actual Iframe element (ID is 'singleframe')
    String iframeID = "singleframe";
    
    // The Text Box INSIDE the iframe
    By frameInputBox = By.xpath("//input[@type='text']");
    
    // A header on the main page to verify we switched back (e.g., 'Frames')
    By mainPageHeader = By.tagName("h1");

    public FramesPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToFramesPage() {
        WebElement menu = driver.findElement(switchToMenu);
        Actions action = new Actions(driver);
        action.moveToElement(menu).perform();
        
        try { Thread.sleep(500); } catch (Exception e) {}
        
        driver.findElement(framesLink).click();
    }

    // --- CORE LOGIC: Switching Context ---
    public void switchToSingleFrame() {
        // We tell Selenium: "Stop looking at the main page, look inside this box"
        driver.switchTo().frame(iframeID);
    }

    public void enterTextInFrame(String text) {
        driver.findElement(frameInputBox).sendKeys(text);
    }
    
    public void switchToMainPage() {
        // Crucial Step: You must switch back to 'defaultContent' to click anything else on the page
        driver.switchTo().defaultContent();
    }
    
    public String getMainPageHeader() {
        return driver.findElement(mainPageHeader).getText();
    }
}

