package io.github.danielcorrea96.serenitycucumber.config;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class TestConfigTest {

    @Test
    @DisplayName("Las URLs por defecto apuntan a los sitios de práctica")
    void defaultUrls() {
        assertThat(TestConfig.saucedemoUrl()).isEqualTo("https://www.saucedemo.com");
        assertThat(TestConfig.bookerUrl()).isEqualTo("https://restful-booker.herokuapp.com");
    }
}
