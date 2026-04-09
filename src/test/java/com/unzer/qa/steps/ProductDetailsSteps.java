package com.unzer.qa.steps;

import org.junit.jupiter.api.Assertions;

import com.unzer.qa.context.TestContext;
import com.unzer.qa.pages.ProductDetailsPage;
import com.unzer.qa.utils.Utility;

import io.cucumber.java.en.Then;

public class ProductDetailsSteps {
    private final ProductDetailsPage productDetailsPage;

    public ProductDetailsSteps(TestContext context) {
        this.productDetailsPage = context.getProductDetailsPage();
    }

    @Then("the unit price is {string}")
    public void verifyUnitPrice(String expectedPrice) {
        Utility utility = new Utility();

        String actualPrice = productDetailsPage.getUnitPrice();
        expectedPrice = utility.normalizePrice(expectedPrice);
        actualPrice = utility.normalizePrice(actualPrice);
        
        Assertions.assertEquals(expectedPrice, actualPrice,
            String.format("Unit price mismatch in details page! Expected: %s, Actual: %s", 
            expectedPrice, 
            actualPrice));
    }

    @Then("the quantity is {int}")
    public void verifyQuantity(int expectedQuantity) {
        int actualQuantity = productDetailsPage.getQuantity();

        Assertions.assertEquals(expectedQuantity, actualQuantity,
            String.format("Quantity mismatch in details page! Expected: %d, Actual: %d", 
            expectedQuantity, 
            actualQuantity));
    }
}