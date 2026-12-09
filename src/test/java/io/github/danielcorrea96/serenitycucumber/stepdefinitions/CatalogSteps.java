package io.github.danielcorrea96.serenitycucumber.stepdefinitions;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.contains;
import static org.hamcrest.Matchers.equalTo;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.github.danielcorrea96.serenitycucumber.questions.TheCart;
import io.github.danielcorrea96.serenitycucumber.questions.TheCatalog;
import io.github.danielcorrea96.serenitycucumber.questions.TheMessage;
import io.github.danielcorrea96.serenitycucumber.screens.LoginScreen;
import io.github.danielcorrea96.serenitycucumber.tasks.AddToCart;
import io.github.danielcorrea96.serenitycucumber.tasks.LoginAs;
import io.github.danielcorrea96.serenitycucumber.tasks.OpenTheStore;
import io.github.danielcorrea96.serenitycucumber.tasks.RemoveFromCart;
import io.github.danielcorrea96.serenitycucumber.tasks.SortCatalog;
import io.github.danielcorrea96.serenitycucumber.tasks.SortCatalog.Order;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import net.serenitybdd.screenplay.Actor;

/** Pasos web de SauceDemo: acceso, catálogo y carrito. */
public class CatalogSteps {

    @Dado("que {actor} abre SauceDemo")
    public void opensTheStore(Actor actor) {
        actor.attemptsTo(OpenTheStore.home());
    }

    @Dado("que {actor} inició sesión como {string}")
    public void isLoggedInAs(Actor actor, String username) {
        actor.attemptsTo(OpenTheStore.home(), LoginAs.user(username));
    }

    @Cuando("{actor} inicia sesión como {string}")
    public void logsInAs(Actor actor, String username) {
        actor.attemptsTo(LoginAs.user(username));
    }

    @Entonces("{actor} ve el catálogo con {int} productos")
    public void seesTheCatalog(Actor actor, int expected) {
        actor.should(seeThat(TheCatalog.productCount(), equalTo(expected)));
    }

    @Entonces("{actor} ve el error {string}")
    public void seesTheLoginError(Actor actor, String message) {
        actor.should(seeThat(TheMessage.shownIn(LoginScreen.ERROR_MESSAGE), equalTo(message)));
    }

    @Cuando("{actor} agrega al carrito {string}")
    public void addsToCart(Actor actor, String products) {
        actor.attemptsTo(AddToCart.products(split(products)));
    }

    @Cuando("{actor} quita del carrito {string}")
    public void removesFromCart(Actor actor, String product) {
        actor.attemptsTo(RemoveFromCart.product(product));
    }

    @Entonces("el contador del carrito de {actor} muestra {int}")
    public void cartBadgeShows(Actor actor, int expected) {
        actor.should(seeThat(TheCart.badgeCount(), equalTo(expected)));
    }

    @Cuando("{actor} ordena el catálogo por precio de menor a mayor")
    public void sortsByPriceAscending(Actor actor) {
        actor.attemptsTo(SortCatalog.by(Order.PRICE_LOW_TO_HIGH));
    }

    @Cuando("{actor} ordena el catálogo por precio de mayor a menor")
    public void sortsByPriceDescending(Actor actor) {
        actor.attemptsTo(SortCatalog.by(Order.PRICE_HIGH_TO_LOW));
    }

    @Entonces("los precios del catálogo de {actor} están en orden ascendente")
    public void pricesAreAscending(Actor actor) {
        List<Double> shown = actor.asksFor(TheCatalog.prices());
        actor.should(seeThat(TheCatalog.prices(), contains(shown.stream().sorted().toArray(Double[]::new))));
    }

    @Entonces("los precios del catálogo de {actor} están en orden descendente")
    public void pricesAreDescending(Actor actor) {
        List<Double> shown = actor.asksFor(TheCatalog.prices());
        actor.should(seeThat(
                TheCatalog.prices(),
                contains(shown.stream().sorted(Comparator.reverseOrder()).toArray(Double[]::new))));
    }

    @Entonces("el carrito de {actor} contiene {string}")
    public void cartContains(Actor actor, String products) {
        actor.should(seeThat(TheCart.productNames(), contains(split(products))));
    }

    static String[] split(String commaSeparated) {
        return Arrays.stream(commaSeparated.split(",")).map(String::trim).toArray(String[]::new);
    }
}
