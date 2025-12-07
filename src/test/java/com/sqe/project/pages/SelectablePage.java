/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class SelectablePage {
    WebDriver driver;

    // --- Menu Locators ---
    By interactionsMenu = By.xpath("//a[contains(text(),'Interactions')]");
    By selectableLink   = By.xpath("//a[contains(text(),'Selectable')]");

    // --- Tab Locators ---
    // The "Serialize" tab which shows the text feedback
    By serializeTab = By.xpath("//a[contains(text(),'Serialize')]");

    // --- Item Locators ---
    // The text result box
    By resultText = By.id("result");

    public SelectablePage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToSelectablePage() {
        Actions action = new Actions(driver);
        WebElement menu = driver.findElement(interactionsMenu);
        action.moveToElement(menu).perform();
        
        try { Thread.sleep(500); } catch (Exception e) {}
        
        driver.findElement(selectableLink).click();
    }

    public void clickSerializeTab() {
        driver.findElement(serializeTab).click();
    }

    public void selectItemByName(String name) {
        // Dynamic XPath to find any item in the list by its text (Saket, Grid, etc.)
        // This is much better than creating 10 different locators!
    	By dynamicItem = By.xpath("//div[@id='Serialize']//li[contains(., '" + name + "')]");
        driver.findElement(dynamicItem).click();
    }

    public String getResultText() {
        return driver.findElement(resultText).getText();
    }
}

