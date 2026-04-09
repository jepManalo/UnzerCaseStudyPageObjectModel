package com.unzer.qa.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class BasePage {

    protected Page page;

    public BasePage(Page page) {
        this.page = page;
    }

    public void navigateMenu(String menuName) {
        Locator menu = page.locator(".nav-item").filter(
            new Locator.FilterOptions().setHasText(menuName))
            .first();

        menu.click();
    }

    public void waitForURLToHave(String keyword) {
        page.waitForURL(String.format("**%s**", keyword));
    }

    public void hoverOverElement(Locator locator) {
        locator.hover();
    }
}