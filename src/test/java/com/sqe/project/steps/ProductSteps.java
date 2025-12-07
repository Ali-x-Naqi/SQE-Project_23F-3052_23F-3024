/**
 * SQE Semester Project
 * Members: Ali Naqi (23F-3052), Wijdan Hyder (23F-3024)
 */

package com.sqe.project.steps;

import com.sqe.project.pages.ProductPage;
import com.sqe.project.utils.BaseClass;
import com.sqe.project.utils.RedisUtil;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class ProductSteps {
    
    ProductPage productPage;

    @When("user searches for product {string}")
    public void user_searches_product(String product) throws InterruptedException {
        productPage = new ProductPage(BaseClass.driver);
        Thread.sleep(1000); 
        System.out.println(">> Searching for: " + product);
        productPage.searchProduct(product);
    }

    @When("user adds the first result to the cart")
    public void user_adds_to_cart() throws InterruptedException {
        Thread.sleep(2000); 
        System.out.println(">> Adding to cart...");
        productPage.addFirstProductToCart();
    }

    @Then("the {string} modal should be visible")
    public void verify_modal(String expectedText) throws InterruptedException {
        Thread.sleep(1000); 
        boolean isVisible = productPage.isAddedModalVisible();
        Assert.assertTrue(isVisible, "Success modal did not appear!");
    }

    // --- NEW STEPS ---

    @When("user clicks on View Cart link in the modal")
    public void user_clicks_view_cart() throws InterruptedException {
        System.out.println(">> Clicking View Cart...");
        productPage.clickViewCart();
        Thread.sleep(2000); // Wait for page to load
    }

    @Then("user should be navigated to the Cart page")
    public void verify_cart_page() {
        String currentUrl = BaseClass.driver.getCurrentUrl();
        System.out.println(">> Current URL: " + currentUrl);
        Assert.assertTrue(currentUrl.contains("view_cart"), "Failed to navigate to Cart page!");
    }

    @Then("user navigates back to continue shopping")
    public void navigate_back() throws InterruptedException {
        System.out.println(">> Navigating back to products...");
        BaseClass.driver.navigate().back();
        Thread.sleep(2000); // Visual wait
    }

    @Then("product test result is logged in Redis")
    public void log_redis() {
        RedisUtil.saveData("Last_Product_Test", "Added_To_Cart_" + System.currentTimeMillis());
    }
}

