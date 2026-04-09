package com.unzer.qa.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class ProductDetailsPage extends BasePage {
    // ---- elements ----
    public final Locator incQuantityButton;
    public final Locator quantity;
    public final Locator itemPrice;
    public final Locator addToCartButton;

    //constructor to initialize the page object
    public ProductDetailsPage(Page page) {
        //calls the parent constructor to initialize the page object
        super(page);

        this.incQuantityButton = page.getByTitle("Hinzufügen");
        this.quantity = page.locator("input[name='add_qty']");
        this.itemPrice = page.locator("[data-oe-expression=\"combination_info['price']\"]");
        this.addToCartButton = page.locator("#add_to_cart");
    }

    public String getUnitPrice() {
        String priceText = itemPrice.textContent().trim();

        return priceText;
    }

    public void increaseQuantity(int times) {
        for (int i = 0; i < times; i++) {
            incQuantityButton.click();
        }
    }

    public int getQuantity() {
        int test = Integer.parseInt(quantity.inputValue().trim());

        return test;
    }

    public void addToCart() {
        addToCartButton.click();
    }
}