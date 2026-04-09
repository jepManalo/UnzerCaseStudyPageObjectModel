package com.unzer.qa.steps;

import java.util.List;
import java.util.Map;

import com.unzer.qa.context.ContextKeys;
import com.unzer.qa.context.ScenarioContext;
import com.unzer.qa.context.TestContext;
import com.unzer.qa.pages.ProductDetailsPage;
import com.unzer.qa.pages.ShopPage;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.When;

public class AddItemsToCartSteps {
    private final ProductDetailsPage productDetailsPage;
    private final ShopPage shopPage;
    private final ScenarioContext scenarioContext;

    public AddItemsToCartSteps(TestContext context) {
        this.productDetailsPage = context.getProductDetailsPage();
        this.shopPage = context.getShopPage();
        this.scenarioContext = context.getScenarioContext();
    }

    @When("the user adds the following items to the cart:")
    public void addUnitsToCart(DataTable dataTable) {
        List<Map<String, String>> items = dataTable.asMaps(String.class, String.class);
        scenarioContext.set(ContextKeys.CART_ITEMS, items);

        for (Map<String, String> row : items) {
            String item = row.get("product");
            String category = row.get("category");
            int quantity = Integer.parseInt(row.get("quantity"));

            shopPage.navigateMenu(category);
            shopPage.searchForItem(item);
            shopPage.selectItem(item);

            //PROBLEM
            productDetailsPage.waitForURLToHave("product");

            if (quantity != 1) {
                // -1 because the default quantity is 1
                productDetailsPage.increaseQuantity(quantity - 1);
            }
            productDetailsPage.addToCart();

            //PROBLEM
            productDetailsPage.waitForURLToHave("cart");
        }
    }
}