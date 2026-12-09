package io.github.danielcorrea96.serenitycucumber.tasks;

import io.github.danielcorrea96.serenitycucumber.screens.InventoryScreen;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

/** Quita un producto del carrito desde el catálogo. */
public class RemoveFromCart implements Task {

    private final String product;

    public RemoveFromCart(String product) {
        this.product = product;
    }

    public static RemoveFromCart product(String product) {
        return Tasks.instrumented(RemoveFromCart.class, product);
    }

    @Override
    @Step("{0} quita del carrito: #product")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(InventoryScreen.removeButtonOf(product)));
    }
}
