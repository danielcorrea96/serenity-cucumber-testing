package io.github.danielcorrea96.serenitycucumber.config;

import net.serenitybdd.model.environment.EnvironmentSpecificConfiguration;
import net.thucydides.model.environment.SystemEnvironmentVariables;
import net.thucydides.model.util.EnvironmentVariables;

/**
 * Lectura de configuración. Prioridad: {@code -Dpropiedad} > variable de entorno >
 * bloque {@code environments} de {@code serenity.conf} > valor por defecto.
 */
public final class TestConfig {

    private static final String SAUCEDEMO_URL = "https://www.saucedemo.com";
    private static final String BOOKER_URL = "https://restful-booker.herokuapp.com";

    private TestConfig() {}

    /** URL base de SauceDemo. */
    public static String saucedemoUrl() {
        return read("webdriver.base.url", SAUCEDEMO_URL);
    }

    /** Contraseña común de los usuarios públicos de SauceDemo (documentada en su página de login). */
    public static String saucedemoPassword() {
        return read("saucedemo.password", "secret_sauce");
    }

    /** URL base de la API de Restful-Booker. */
    public static String bookerUrl() {
        return read("restful.booker.url", BOOKER_URL);
    }

    /** Usuario administrador público de Restful-Booker (documentado en su sitio). */
    public static String bookerUsername() {
        return read("restful.booker.username", "admin");
    }

    /** Contraseña del administrador público de Restful-Booker. */
    public static String bookerPassword() {
        return read("restful.booker.password", "password123");
    }

    private static String read(String key, String defaultValue) {
        EnvironmentVariables variables = SystemEnvironmentVariables.currentEnvironmentVariables();
        return EnvironmentSpecificConfiguration.from(variables)
                .getOptionalProperty(key)
                .orElse(defaultValue);
    }
}
