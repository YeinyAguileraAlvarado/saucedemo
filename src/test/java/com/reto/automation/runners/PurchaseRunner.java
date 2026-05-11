package com.reto.automation.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)

@CucumberOptions(
        features = "src/test/resources/features/compra.feature",
        glue = "com.reto.automation.stepdefinitions",
        snippets = CucumberOptions.SnippetType.CAMELCASE
)

public class PurchaseRunner {
}