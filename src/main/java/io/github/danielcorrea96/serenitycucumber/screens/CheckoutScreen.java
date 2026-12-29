package io.github.danielcorrea96.serenitycucumber.screens;

import net.serenitybdd.screenplay.targets.Target;

/** Pasos de checkout de SauceDemo: datos del comprador, resumen y confirmación. */
public final class CheckoutScreen {

    public static final Target FIRST_NAME = Target.the("campo nombre").locatedBy("[data-test='firstName']");
    public static final Target LAST_NAME = Target.the("campo apellido").locatedBy("[data-test='lastName']");
    public static final Target POSTAL_CODE = Target.the("campo código postal").locatedBy("[data-test='postalCode']");
    public static final Target CONTINUE_BUTTON = Target.the("botón continuar").locatedBy("[data-test='continue']");
    public static final Target ERROR_MESSAGE = Target.the("mensaje de error").locatedBy("[data-test='error']");
    /** Lo que aparece tras pulsar Continuar: el resumen (botón finalizar) o el error de validación. */
    public static final Target CONTINUE_RESULT =
            Target.the("resumen o mensaje de error").locatedBy("[data-test='finish'], [data-test='error']");
    public static final Target ITEM_TOTAL = Target.the("subtotal").locatedBy("[data-test='subtotal-label']");
    public static final Target FINISH_BUTTON = Target.the("botón finalizar").locatedBy("[data-test='finish']");
    public static final Target CONFIRMATION = Target.the("confirmación").locatedBy("[data-test='complete-header']");

    private CheckoutScreen() {}
}
