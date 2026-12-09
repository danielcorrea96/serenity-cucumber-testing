package io.github.danielcorrea96.serenitycucumber.screens;

import net.serenitybdd.screenplay.targets.Target;

/** Carrito de compras de SauceDemo. */
public final class CartScreen {

    public static final Target ITEM_NAMES = Target.the("productos del carrito").locatedBy(".inventory_item_name");
    public static final Target CHECKOUT_BUTTON = Target.the("botón checkout").locatedBy("[data-test='checkout']");

    private CartScreen() {}
}
