package com.unzer.qa.hooks;

import com.unzer.qa.context.TestContext;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
    private final TestContext context;  

    public Hooks(TestContext context) {
        this.context = context;
    }

    @Before
    public void setup() {
        context.init();
    }

    @After
    public void tearDown() {
        context.close();
    }
}