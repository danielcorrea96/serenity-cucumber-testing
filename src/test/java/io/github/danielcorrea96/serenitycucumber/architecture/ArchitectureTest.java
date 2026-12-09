package io.github.danielcorrea96.serenitycucumber.architecture;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.Architectures.layeredArchitecture;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import org.openqa.selenium.By;

/**
 * Reglas de docs/CONVENTIONS.md comprobadas en cada {@code ./gradlew test}.
 * Si una regla cambia, se cambia aquí y en CONVENTIONS.md a la vez.
 */
@AnalyzeClasses(packages = ArchitectureTest.BASE, importOptions = ImportOption.DoNotIncludeJars.class)
class ArchitectureTest {

    static final String BASE = "io.github.danielcorrea96.serenitycucumber";

    @ArchTest
    static final ArchRule layers_only_depend_downwards = layeredArchitecture()
            .consideringOnlyDependenciesInLayers()
            .layer("Config").definedBy(BASE + ".config..")
            .layer("Screens").definedBy(BASE + ".screens..")
            .layer("Api").definedBy(BASE + ".api..")
            .layer("Tasks").definedBy(BASE + ".tasks..")
            .layer("Questions").definedBy(BASE + ".questions..")
            .layer("Tests").definedBy(BASE + ".stepdefinitions..", BASE + ".runners..")
            .whereLayer("Tests").mayNotBeAccessedByAnyLayer()
            .whereLayer("Tasks").mayOnlyBeAccessedByLayers("Tests")
            .whereLayer("Questions").mayOnlyBeAccessedByLayers("Tests")
            .whereLayer("Screens").mayOnlyBeAccessedByLayers("Tasks", "Questions", "Tests")
            .whereLayer("Api").mayOnlyBeAccessedByLayers("Tasks", "Tests")
            .whereLayer("Config").mayOnlyBeAccessedByLayers("Api", "Tasks", "Tests");

    @ArchTest
    static final ArchRule locators_only_in_screens = noClasses()
            .that().resideOutsideOfPackages(BASE + ".screens..", BASE + ".architecture..")
            .should().dependOnClassesThat().belongToAnyOf(By.class)
            .because("los localizadores se definen solo en screens/ (page objects)");

    @ArchTest
    static final ArchRule restassured_only_in_api_and_questions = noClasses()
            .that().resideOutsideOfPackages(BASE + ".api..", BASE + ".questions..")
            .should().dependOnClassesThat().resideInAnyPackage("io.restassured..", "net.serenitybdd.rest..")
            .because("las llamadas HTTP viven en api/ y solo las Questions leen la última respuesta");

    @ArchTest
    static final ArchRule no_thread_sleep = noClasses()
            .should().callMethod(Thread.class, "sleep", long.class)
            .because("se espera con las esperas de Serenity, nunca con pausas fijas");

    @ArchTest
    static final ArchRule no_assertions_outside_stepdefinitions = noClasses()
            .that().resideOutsideOfPackages(BASE + ".stepdefinitions..", BASE + ".runners..", BASE + ".architecture..")
            .and().haveSimpleNameNotEndingWith("Test")
            .should().dependOnClassesThat().resideInAnyPackage("org.assertj..", "org.hamcrest..", "org.junit..")
            .because("las verificaciones de negocio van solo en los steps (Entonces)");

    @ArchTest
    static final ArchRule questions_do_not_assert = noClasses()
            .that().resideInAPackage(BASE + ".questions..")
            .should().dependOnClassesThat().resideInAPackage("net.serenitybdd.screenplay.ensure..")
            .because("una Question devuelve un valor; el step decide si es correcto");

    @ArchTest
    static final ArchRule tasks_do_not_assert = noClasses()
            .that().resideInAPackage(BASE + ".tasks..")
            .should().dependOnClassesThat().resideInAnyPackage("net.serenitybdd.screenplay.ensure..", "org.hamcrest..")
            .because("una Task actúa; no verifica");
}
