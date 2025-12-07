/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ResizablePage {
    WebDriver driver;

    // --- Menu Locators ---
    By interactionsMenu = By.xpath("//a[contains(text(),'Interactions')]");
    By resizableLink    = By.xpath("//a[contains(text(),'Resizable')]");

    // --- Resizable Box Locators ---
    // The main box being resized
    By resizableBox = By.id("resizable");
    
    // The little icon in the bottom-right corner that you grab
    By resizeHandle = By.xpath("//div[contains(@class, 'ui-resizable-se')]");

    public ResizablePage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToResizablePage() {
        Actions action = new Actions(driver);
        WebElement menu = driver.findElement(interactionsMenu);
        action.moveToElement(menu).perform();
        
        try { Thread.sleep(500); } catch (Exception e) {}
        
        driver.findElement(resizableLink).click();
    }

    public int getBoxWidth() {
        // We get the 'style' attribute (e.g., "width: 200px;") and parse the number
        WebElement box = driver.findElement(resizableBox);
        return box.getSize().getWidth();
    }

    public void resizeBox(int xOffset, int yOffset) {
        WebElement handle = driver.findElement(resizeHandle);
        Actions action = new Actions(driver);
        
        // Scroll into view first
        // Scroll into view (Center it to avoid header overlap)
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", handle);
        try { Thread.sleep(500); } catch (Exception e) {}

        // Click handle -> Drag it by X, Y pixels -> Release
        action.clickAndHold(handle)
              .moveByOffset(xOffset, yOffset)
              .release()
              .build()
              .perform();
    }
}
