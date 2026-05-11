package com.reto.automation.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import com.reto.automation.constants.Credentials;
import static com.reto.automation.userinterfaces.LoginPage.*;

/**
 * Task encargado de realizar login en SauceDemo
 */
public class Login implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(

                Enter.theValue(Credentials.USERNAME).into(USERNAME),
                Enter.theValue(Credentials.PASSWORD).into(PASSWORD),
                Click.on(LOGIN_BUTTON)

        );
    }

    public static Login successfully() {
        return new Login();
    }
}