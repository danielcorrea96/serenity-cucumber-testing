package io.github.danielcorrea96.serenitycucumber.tasks;

import io.github.danielcorrea96.serenitycucumber.config.TestConfig;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

/** Abre SauceDemo en el navegador. */
public class OpenTheStore implements Task {

    public static OpenTheStore home() {
        return Tasks.instrumented(OpenTheStore.class);
    }

    @Override
    @Step("{0} abre SauceDemo")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url(TestConfig.saucedemoUrl()));
    }
}
