package com.reto.automation.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class LoginPage {

    public static final Target USERNAME =
            Target.the("campo username")
                    .locatedBy("#user-name");

    public static final Target PASSWORD =
            Target.the("campo password")
                    .locatedBy("#password");

    public static final Target LOGIN_BUTTON =
            Target.the("boton login")
                    .locatedBy("#login-button");
}