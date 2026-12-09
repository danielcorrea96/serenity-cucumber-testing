package io.github.danielcorrea96.serenitycucumber.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.ParameterType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

/** Prepara el escenario: un elenco de actores nuevo por escenario y el tipo de parámetro {actor}. */
public class Hooks {

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    /** Permite escribir "Dado que Ana ..." en los pasos: el nombre en mayúscula inicial es un actor. */
    @ParameterType("[A-Z][a-z]+")
    public Actor actor(String name) {
        return OnStage.theActorCalled(name);
    }
}
