/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.pages;

import java.io.File;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class FileUploadPage {
    WebDriver driver;

    // --- Menu Locators ---
    By moreMenu       = By.xpath("//a[contains(text(),'More')]");
    By fileUploadLink = By.xpath("//a[contains(text(),'File Upload')]");

    // --- File Upload Page Locators ---
    By fileInput = By.xpath("//input[@type='file']");
    
    // The specific "Upload" button (Start Upload)
    By uploadButton = By.xpath("//button[contains(@class, 'fileinput-upload')]");
    
    // The "Remove" button (Visible only after upload)
    By removeButton = By.xpath("//button[contains(@class, 'fileinput-remove')]");

    public FileUploadPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToFileUploadPage() {
        Actions action = new Actions(driver);
        WebElement menu = driver.findElement(moreMenu);
        action.moveToElement(menu).perform();
        
        try { Thread.sleep(500); } catch (Exception e) {}
        
        driver.findElement(fileUploadLink).click();
    }

    public void browseFile(String fileName) {
        // 1. Prepare file path
        String filePath = System.getProperty("user.dir") + "/src/test/resources/testData/" + fileName;
        File file = new File(filePath);
        if(!file.exists()) {
            throw new RuntimeException("Test file not found: " + filePath);
        }

        // 2. Send path to input (This simulates selecting the file)
        driver.findElement(fileInput).sendKeys(filePath);
    }
    
    // NEW METHOD: Actually click the upload button
    public void clickUploadButton() {
        if(driver.findElement(uploadButton).isEnabled()) {
            // Use JS Click to avoid "Element Click Intercepted" by Ads
            WebElement btn = driver.findElement(uploadButton);
            ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);
        }
    }
    
    public boolean isFileUploaded() {
        try {
            // Verify the Remove button is visible
            return driver.findElement(removeButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
