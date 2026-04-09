package com.unzer.qa.pages;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class CartPage extends BasePage {
    // ---- elements ----
    public final Locator subTotalExclTax;
    public final Locator tax;
    public final Locator totalInclTax;
    public final Locator productList;
    public final Locator productNameList;
    public final Locator productQuantityList;
    public final Locator productPriceList;

    //constructor to initialize the page object
    public CartPage(Page page) {
        //calls the parent constructor to initialize the page object
        super(page);

        this.subTotalExclTax = page.locator("#order_total_untaxed .monetary_field");
        this.tax = page.locator("#order_total_taxes .monetary_field");
        this.totalInclTax = page.locator("#order_total .monetary_field");
        this.productList = page.locator("#cart_products");
        this.productNameList = productList.locator(".td-product_name").getByRole(AriaRole.LINK);
        this.productQuantityList = productList.locator(".td-qty").locator("input");
        this.productPriceList = productList.locator(".td-price[name='price'] span");
    }

    public String getSubTotalExclTax() {
        return subTotalExclTax.textContent().trim();
    }

    public String getTax() {
        return tax.textContent().trim();
    }

    public String getTotalInclTax() {
        return totalInclTax.textContent().trim();
    }

    public List<Map<String, String>> getCartItems() {
        List<Map<String, String>> items = new ArrayList<>();
        int itemCount = productNameList.count();

        for (int i = 0; i < itemCount; i++) {
            String productName = productNameList.nth(i).textContent().trim();
            String quantityStr = productQuantityList.nth(i).textContent().trim();
            String priceStr = productPriceList.nth(i).textContent().trim();
            int quantity = Integer.parseInt(quantityStr);

            Map<String, String> item = new HashMap<>();
            item.put("product", productName);
            item.put("quantity", String.valueOf(quantityStr));
            item.put("price", priceStr);
            items.add(item);

            System.out.println("Product Name: " + productName);
            System.out.println("quantity: " + quantityStr);
            System.out.println("Price: " + priceStr );
        }

        return items;
    }
}