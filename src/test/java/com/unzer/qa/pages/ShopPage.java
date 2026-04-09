package com.unzer.qa.pages;

import java.util.List;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class ShopPage extends BasePage {
    // ---- elements ----
    public final Locator cookieAcceptButton;
    public final Locator searchInput;
    public final Locator searchItems;
    public final Locator searchItemNames;

    //constructor to initialize the page object
    public ShopPage(Page page) {
        //calls the parent constructor to initialize the page object
        super(page);

        this.cookieAcceptButton = page.locator("#cookiescript_accept");
        this.searchInput = page.getByPlaceholder("Suchen...");
        this.searchItems = page.locator(".dropdown-menu.show .dropdown-item");
        this.searchItemNames = searchItems.locator("h6");
    }

    public void openShop() {
        page.navigate("https://portal.tillhub.com/shop");
        cookieAcceptButton.click();
    }

    public void searchForItem(String productName) {
        searchInput.click();
        //PROBLEM
        searchInput.fill(productName);
        //PROBLEM
        searchItems.first().waitFor();
    }

    public List<String> getSearchItemNames(String expectedProduct) {
        List<String> searchItemNamesText = searchItemNames.allTextContents();

        return searchItemNamesText;
    }

    public int getNumberOfProduct(String productName) {
        Locator product = searchItems.filter(new Locator.FilterOptions().setHasText(productName));

        return product.count();
    }  

    public void selectItem(String productName) {
        searchItems.filter(new Locator.FilterOptions().setHasText(productName)).click();
    }    
}