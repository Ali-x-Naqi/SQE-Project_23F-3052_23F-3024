/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductPage {
    WebDriver driver;
    WebDriverWait wait;

    // --- Locators ---
    By searchBox = By.id("search_product");
    By searchBtn = By.id("submit_search");
    
    By firstProduct = By.xpath("(//div[@class='productinfo text-center'])[1]");
    By addToCartBtn = By.xpath("(//a[contains(text(),'Add to cart')])[1]");
    
    // The "Added!" success modal
    By successModal = By.xpath("//h4[contains(text(),'Added!')]");
    
    // NEW: "View Cart" link inside the modal
    By viewCartLink = By.xpath("//u[contains(text(),'View Cart')]");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void searchProduct(String productName) {
        driver.findElement(searchBox).sendKeys(productName);
        driver.findElement(searchBtn).click();
    }

 // Add this import at the top

    public void addFirstProductToCart() {
        WebElement product = driver.findElement(firstProduct);
        Actions action = new Actions(driver);
        action.scrollToElement(product).perform();
        
        // Wait for the button to be present
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(addToCartBtn));
        
        // FIX: Use JavaScript to click. This ignores overlays/animations.
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", btn);
    }

    public boolean isAddedModalVisible() {
        try {
            WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(successModal));
            return modal.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // NEW METHOD: Click View Cart
    public void clickViewCart() {
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(viewCartLink));
        link.click();
    }
}

