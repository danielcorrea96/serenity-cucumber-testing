package io.github.danielcorrea96.serenitycucumber.tasks;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import io.github.danielcorrea96.serenitycucumber.screens.CartScreen;
import io.github.danielcorrea96.serenitycucumber.screens.CheckoutScreen;
import io.github.danielcorrea96.serenitycucumber.screens.InventoryScreen;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

/** Recorre el checkout: abre el carrito, pulsa Checkout y rellena los datos del comprador. */
public class Checkout implements Task {

    private final String firstName;
    private final String lastName;
    private final String postalCode;

    public Checkout(String firstName, String lastName, String postalCode) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.postalCode = postalCode;
    }

    /** Llega hasta el resumen de la compra con los datos del comprador (pueden ir vacíos). */
    public static Checkout asBuyer(String firstName, String lastName, String postalCode) {
        return Tasks.instrumented(Checkout.class, firstName, lastName, postalCode);
    }

    @Override
    @Step("{0} hace el checkout con nombre '#firstName', apellido '#lastName' y código postal '#postalCode'")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(InventoryScreen.CART_LINK),
                WaitUntil.the(CartScreen.CHECKOUT_BUTTON, isVisible()),
                Click.on(CartScreen.CHECKOUT_BUTTON),
                Enter.theValue(firstName).into(CheckoutScreen.FIRST_NAME),
                Enter.theValue(lastName).into(CheckoutScreen.LAST_NAME),
                Enter.theValue(postalCode).into(CheckoutScreen.POSTAL_CODE),
                Click.on(CheckoutScreen.CONTINUE_BUTTON));
    }
}
