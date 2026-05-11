package com.reto.automation.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import static com.reto.automation.userinterfaces.CheckoutPage.*;

public class Checkout implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(

                WaitUntil.the(CHECKOUT_BUTTON, isVisible())
                        .forNoMoreThan(10)
                        .seconds(),

                Click.on(CHECKOUT_BUTTON),

                WaitUntil.the(FIRST_NAME, isVisible())
                        .forNoMoreThan(10)
                        .seconds(),

                Enter.theValue("Martin").into(FIRST_NAME),

                Enter.theValue("Perez").into(LAST_NAME),

                Enter.theValue("15001").into(POSTAL_CODE),

                Click.on(CONTINUE_BUTTON),

                WaitUntil.the(FINISH_BUTTON, isVisible())
                        .forNoMoreThan(10)
                        .seconds(),

                Click.on(FINISH_BUTTON)

        );
    }

    public static Checkout complete() {
        return new Checkout();
    }
}