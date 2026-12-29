package io.github.danielcorrea96.serenitycucumber.tasks;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

import java.time.Duration;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.JavaScriptClick;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Hace clic y comprueba que la página reaccionó (aparece otro elemento). Si el clic se pierde, lo repite hasta
 * {@value #MAX_ATTEMPTS} veces; al final exige que el elemento esperado sea visible.
 *
 * <p>El primer intento es un clic normal de Selenium. Los siguientes son un clic por JavaScript: desde diciembre
 * de 2026 los botones de SauceDemo en CI ignoran el clic nativo (ni el headless nuevo de Chrome ni Selenium 4.54
 * lo arreglan), y el clic por JavaScript sí dispara su manejador.
 */
public class ClickUntil implements Task {

    private static final int MAX_ATTEMPTS = 3;
    private static final Duration REACTION_TIMEOUT = Duration.ofSeconds(3);

    private final Target clickTarget;
    private final Target expected;
    private final String clickName;
    private final String expectedName;

    public ClickUntil(Target clickTarget, Target expected) {
        this.clickTarget = clickTarget;
        this.expected = expected;
        this.clickName = clickTarget.getName();
        this.expectedName = expected.getName();
    }

    /** Hace clic en {@code clickTarget} hasta que {@code expected} aparezca en la página. */
    public static ClickUntil on(Target clickTarget, Target expected) {
        return Tasks.instrumented(ClickUntil.class, clickTarget, expected);
    }

    @Override
    @Step("{0} hace clic en #clickName y espera ver #expectedName")
    public <T extends Actor> void performAs(T actor) {
        for (int attempt = 1; attempt <= MAX_ATTEMPTS && !appears(actor); attempt++) {
            actor.attemptsTo(attempt == 1 ? Click.on(clickTarget) : JavaScriptClick.on(clickTarget));
            if (attempt < MAX_ATTEMPTS) {
                waitForReaction(actor);
            }
        }
        actor.attemptsTo(WaitUntil.the(expected, isVisible()));
    }

    private boolean appears(Actor actor) {
        return !expected.resolveAllFor(actor).isEmpty();
    }

    private void waitForReaction(Actor actor) {
        try {
            new WebDriverWait(BrowseTheWeb.as(actor).getDriver(), REACTION_TIMEOUT).until(driver -> appears(actor));
        } catch (TimeoutException ignored) {
            // El siguiente intento repite el clic.
        }
    }
}
