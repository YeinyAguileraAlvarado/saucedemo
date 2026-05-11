package com.reto.automation.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import net.serenitybdd.screenplay.actions.Click;

import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import static com.reto.automation.userinterfaces.ProductsPage.*;

/**
 * Task encargado de agregar productos al carrito
 * y visualizar el carrito de compras.
 */
public class AddProducts implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(

                WaitUntil.the(PRODUCT_ONE, isVisible())
                        .forNoMoreThan(10)
                        .seconds(),

                Click.on(PRODUCT_ONE),

                WaitUntil.the(PRODUCT_TWO, isVisible())
                        .forNoMoreThan(10)
                        .seconds(),

                Click.on(PRODUCT_TWO),

                WaitUntil.the(CART, isVisible())
                        .forNoMoreThan(10)
                        .seconds(),

                Click.on(CART)

        );
    }

    public static AddProducts toCart() {
        return new AddProducts();
    }
}