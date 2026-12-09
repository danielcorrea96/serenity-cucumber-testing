package io.github.danielcorrea96.serenitycucumber.stepdefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.ParameterType;
import io.cucumber.java.Scenario;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.thucydides.core.webdriver.ThucydidesWebDriverSupport;

/** Prepara el escenario: un elenco de actores nuevo por escenario y el tipo de parámetro {actor}. */
public class Hooks {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    /** Si un escenario web falla, deja en el log la URL y el inicio de la página para diagnosticarlo en CI. */
    @After
    public void logPageOnFailure(Scenario scenario) {
        if (scenario.isFailed() && ThucydidesWebDriverSupport.isDriverInstantiated()) {
            var driver = ThucydidesWebDriverSupport.getDriver();
            String source = driver.getPageSource();
            System.out.println("[diagnóstico] " + scenario.getName() + " | URL=" + driver.getCurrentUrl()
                    + " | HTML=" + source.substring(0, Math.min(source.length(), 1500)));
        }
    }

    /** Permite escribir "Dado que Ana ..." en los pasos: el nombre en mayúscula inicial es un actor. */
    @ParameterType("[A-Z][a-z]+")
    public Actor actor(String name) {
        return OnStage.theActorCalled(name);
    }
}
