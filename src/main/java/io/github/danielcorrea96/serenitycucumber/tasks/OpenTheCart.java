package io.github.danielcorrea96.serenitycucumber.tasks;

import io.github.danielcorrea96.serenitycucumber.screens.CartScreen;
import io.github.danielcorrea96.serenitycucumber.screens.InventoryScreen;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;

/** Abre el carrito desde el icono de la cabecera. */
public class OpenTheCart implements Task {

    public static OpenTheCart now() {
        return Tasks.instrumented(OpenTheCart.class);
    }

    @Override
    @Step("{0} abre el carrito")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(ClickUntil.on(InventoryScreen.CART_LINK, CartScreen.CHECKOUT_BUTTON));
    }
}
