package com.reto.automation.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class ProductsPage {

    public static final Target PRODUCT_ONE =
            Target.the("producto uno")
                    .locatedBy("#add-to-cart-sauce-labs-backpack");

    public static final Target PRODUCT_TWO =
            Target.the("producto dos")
                    .locatedBy("#add-to-cart-sauce-labs-bike-light");

    public static final Target CART =
            Target.the("carrito")
                    .locatedBy(".shopping_cart_link");
}