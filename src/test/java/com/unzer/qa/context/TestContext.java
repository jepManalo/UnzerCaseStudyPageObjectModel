package com.unzer.qa.context;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.unzer.qa.pages.CartPage;
import com.unzer.qa.pages.ProductDetailsPage;
import com.unzer.qa.pages.ShopPage;

public class TestContext {
    public Playwright playwright;
    public Browser browser;
    public BrowserContext broserContext;
    public Page page;

    private ShopPage shopPage;
    private ProductDetailsPage productDetailsPage;
    private CartPage cartPage;

    private final ScenarioContext scenarioContext = new ScenarioContext();

    public void init() {
        playwright = Playwright.create();

        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
        
        broserContext = browser.newContext();
        page = broserContext.newPage(); 
    }

    public Page getPage() {
        return page;
    }

    public ShopPage getShopPage() {
        if (shopPage == null) {
            shopPage = new ShopPage(page);
        }

        return shopPage;
    }

    public ProductDetailsPage getProductDetailsPage() {
        if (productDetailsPage == null) {
            productDetailsPage = new ProductDetailsPage(page);
        }
        
        return productDetailsPage;
    }

    public CartPage getCartPage() {
        if (cartPage == null) {
            cartPage = new CartPage(page);
        }
        
        return cartPage;
    }

    public ScenarioContext getScenarioContext() {
        return scenarioContext;
    }

    public void close() {
        broserContext.close();
        browser.close();
        playwright.close();
    }
}