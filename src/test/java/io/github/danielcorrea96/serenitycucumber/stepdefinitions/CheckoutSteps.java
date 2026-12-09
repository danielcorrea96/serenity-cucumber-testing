package io.github.danielcorrea96.serenitycucumber.stepdefinitions;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.equalTo;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.github.danielcorrea96.serenitycucumber.questions.TheMessage;
import io.github.danielcorrea96.serenitycucumber.screens.CheckoutScreen;
import io.github.danielcorrea96.serenitycucumber.tasks.Checkout;
import io.github.danielcorrea96.serenitycucumber.tasks.FinishPurchase;
import io.github.danielcorrea96.serenitycucumber.tasks.OpenTheCart;
import net.serenitybdd.screenplay.Actor;

/** Pasos web de SauceDemo: carrito y checkout. */
public class CheckoutSteps {

    @Cuando("{actor} hace el checkout con nombre {string}, apellido {string} y código postal {string}")
    public void checksOut(Actor actor, String firstName, String lastName, String postalCode) {
        actor.attemptsTo(Checkout.asBuyer(firstName, lastName, postalCode));
    }

    @Cuando("{actor} finaliza la compra")
    public void finishesThePurchase(Actor actor) {
        actor.attemptsTo(FinishPurchase.now());
    }

    @Cuando("{actor} abre el carrito")
    public void opensTheCart(Actor actor) {
        actor.attemptsTo(OpenTheCart.now());
    }

    @Entonces("{actor} ve el subtotal {string}")
    public void seesTheItemTotal(Actor actor, String expected) {
        actor.should(seeThat(TheMessage.shownIn(CheckoutScreen.ITEM_TOTAL), equalTo(expected)));
    }

    @Entonces("{actor} ve la confirmación {string}")
    public void seesTheConfirmation(Actor actor, String expected) {
        actor.should(seeThat(TheMessage.shownIn(CheckoutScreen.CONFIRMATION), equalTo(expected)));
    }

    @Entonces("{actor} ve el error de checkout {string}")
    public void seesTheCheckoutError(Actor actor, String expected) {
        actor.should(seeThat(TheMessage.shownIn(CheckoutScreen.ERROR_MESSAGE), equalTo(expected)));
    }
}
