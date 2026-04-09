package com.unzer.qa.steps;

import java.util.List;

import org.junit.jupiter.api.Assertions;

import com.unzer.qa.context.TestContext;
import com.unzer.qa.pages.ShopPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ShopSteps {
    private final ShopPage shopPage;

    public ShopSteps(TestContext context) {
        this.shopPage = context.getShopPage();
    }

    @Given("the user is on the Tillhub shop")
    public void openShop() {
        shopPage.openShop();
    }

    @When("the user searches for {string}")
    public void searchForProduct(String keyword) {
        shopPage.searchForItem(keyword);
    }

    @Then("the user can see results list contains {string}")
    public void verifySearchResults(String expectedProduct) {
        List<String> searchItemNames = shopPage.getSearchItemNames(expectedProduct);
        boolean isFound = searchItemNames.stream().anyMatch(x -> x.contains(expectedProduct));

        Assertions.assertTrue(
            isFound,
            String.format(
                "Expected product '%s' not found in search results: %s",
                expectedProduct,
                searchItemNames
            )
        );
    }

    @Then("the user can see only 1 product in the search results for {string}")
    public void verifyNumberOfProducts(String productName) {
        int count = shopPage.getNumberOfProduct(productName);

        Assertions.assertEquals(
            1, 
            count, 
            String.format("More than 1 product in search results for '%s'", productName));
    }
}