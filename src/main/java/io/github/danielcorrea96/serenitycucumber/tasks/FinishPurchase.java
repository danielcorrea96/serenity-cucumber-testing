package io.github.danielcorrea96.serenitycucumber.tasks;

import io.github.danielcorrea96.serenitycucumber.screens.CheckoutScreen;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

/** Confirma la compra desde el resumen. */
public class FinishPurchase implements Task {

    public static FinishPurchase now() {
        return Tasks.instrumented(FinishPurchase.class);
    }

    @Override
    @Step("{0} finaliza la compra")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Click.on(CheckoutScreen.FINISH_BUTTON));
    }
}
