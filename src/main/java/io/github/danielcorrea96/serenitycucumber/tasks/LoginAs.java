package io.github.danielcorrea96.serenitycucumber.tasks;

import io.github.danielcorrea96.serenitycucumber.config.TestConfig;
import io.github.danielcorrea96.serenitycucumber.screens.LoginScreen;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

/** Inicia sesión con uno de los usuarios públicos de SauceDemo. */
public class LoginAs implements Task {

    private final String username;

    public LoginAs(String username) {
        this.username = username;
    }

    public static LoginAs user(String username) {
        return Tasks.instrumented(LoginAs.class, username);
    }

    @Override
    @Step("{0} inicia sesión como #username")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(username).into(LoginScreen.USERNAME),
                Enter.theValue(TestConfig.saucedemoPassword()).into(LoginScreen.PASSWORD),
                Click.on(LoginScreen.LOGIN_BUTTON));
    }
}
