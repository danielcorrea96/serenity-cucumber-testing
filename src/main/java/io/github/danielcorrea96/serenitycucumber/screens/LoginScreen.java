package io.github.danielcorrea96.serenitycucumber.screens;

import net.serenitybdd.screenplay.targets.Target;

/** Pantalla de inicio de sesión de SauceDemo. */
public final class LoginScreen {

    public static final Target USERNAME = Target.the("campo usuario").locatedBy("#user-name");
    public static final Target PASSWORD = Target.the("campo contraseña").locatedBy("#password");
    public static final Target LOGIN_BUTTON = Target.the("botón login").locatedBy("#login-button");
    public static final Target ERROR_MESSAGE =
            Target.the("mensaje de error").locatedBy("[data-test='error']");

    private LoginScreen() {}
}
