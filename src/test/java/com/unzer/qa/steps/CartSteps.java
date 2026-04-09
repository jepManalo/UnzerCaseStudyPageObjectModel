package com.unzer.qa.steps;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Assertions;

import com.unzer.qa.context.ContextKeys;
import com.unzer.qa.context.ScenarioContext;
import com.unzer.qa.context.TestContext;
import com.unzer.qa.pages.CartPage;
import com.unzer.qa.utils.Utility;

import io.cucumber.java.en.Then;

public class CartSteps {
    private final CartPage cartPage;
    private final ScenarioContext scenarioContext;

    public CartSteps(TestContext context) {
        this.cartPage = context.getCartPage();
        this.scenarioContext = context.getScenarioContext();
    }

    Utility utility = new Utility();

    @Then("the correct products are in the cart")
    public void verifyCartItems(){
        List<Map<String, String>> expectedItems = scenarioContext.get(ContextKeys.CART_ITEMS, List.class);

        List<Map<String, String>> actualItems = cartPage.getCartItems();

        Assertions.assertEquals(expectedItems.size(), actualItems.size());
    }

    @Then("the subtotal excl. tax is {string}")
    public void getSubTotal(String subTotal){
        //Remove Hover popup if it appears
        cartPage.hoverOverElement(cartPage.productList);

        String expectedSubTotal = utility.normalizePrice(subTotal);
        String actualSubTotal = utility.normalizePrice(cartPage.getSubTotalExclTax());

        Assertions.assertEquals(expectedSubTotal, actualSubTotal);
    }

    @Then("the tax is {string}")
    public void getTax(String tax){
        String expectedTax = utility.normalizePrice(tax);
        String actualTax = utility.normalizePrice(cartPage.getTax());

        Assertions.assertEquals(expectedTax, actualTax);
    }

    @Then("the total incl. tax is {string}")
    public void getTotal(String total){
        String expectedTotal = utility.normalizePrice(total);
        String actualTotal = utility.normalizePrice(cartPage.getTotalInclTax());

        Assertions.assertEquals(expectedTotal, actualTotal);
    }
}