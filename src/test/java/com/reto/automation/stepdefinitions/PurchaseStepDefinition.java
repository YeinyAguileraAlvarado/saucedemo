package com.reto.automation.stepdefinitions;

import com.reto.automation.questions.ValidatePurchase;
import com.reto.automation.tasks.AddProducts;
import com.reto.automation.tasks.Checkout;
import com.reto.automation.tasks.Login;
import com.reto.automation.tasks.OpenSauceDemo;
import com.reto.automation.utils.DriverConfiguration;

import io.cucumber.java.Before;
import io.cucumber.java.en.*;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

import net.thucydides.core.annotations.Managed;

import org.openqa.selenium.WebDriver;

import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.MatcherAssert.assertThat;

public class PurchaseStepDefinition {

    @Managed(driver = "chrome")
    WebDriver driver;

    Actor actor = Actor.named("Martin");

    @Before
    public void setup() {

        DriverConfiguration.configureDriver();

        actor.can(
                BrowseTheWeb.with(driver)
        );
    }

    @Given("que el usuario abre SauceDemo")
    public void openPage() {

        actor.wasAbleTo(
                OpenSauceDemo.page()
        );
    }

    @When("inicia sesion con credenciales validas")
    public void login() {

        actor.attemptsTo(
                Login.successfully()
        );
    }

    @And("agrega dos productos al carrito")
    public void addProducts() {

        actor.attemptsTo(
                AddProducts.toCart()
        );
    }

    @And("visualiza el carrito")
    public void cart() {

    }

    @And("completa el formulario de compra")
    public void checkout() {

        actor.attemptsTo(
                Checkout.complete()
        );
    }

    @Then("finaliza la compra exitosamente")
    public void validatePurchase() {

        assertThat(
                ValidatePurchase.message().answeredBy(actor),
                equalTo("Thank you for your order!")
        );
    }
}