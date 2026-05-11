package com.reto.automation.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import net.serenitybdd.screenplay.questions.Text;

import static com.reto.automation.userinterfaces.CheckoutPage.SUCCESS_MESSAGE;

/**
 * Question encargada de validar
 * el mensaje final de compra exitosa.
 */
public class ValidatePurchase implements Question<String> {

    @Override
    public String answeredBy(Actor actor) {

        return Text.of(SUCCESS_MESSAGE)
                .answeredBy(actor);
    }

    public static ValidatePurchase message() {
        return new ValidatePurchase();
    }
}