plugins {
    java
    alias(libs.plugins.serenity)
    alias(libs.plugins.spotless)
}

group = "io.github.danielcorrea96"
version = "1.0.0"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

// Formato mínimo (ver docs/CONVENTIONS.md): ./gradlew spotlessApply lo corrige, spotlessCheck lo verifica en CI.
spotless {
    java {
        target("src/**/*.java")
        importOrder()
        removeUnusedImports()
        trimTrailingWhitespace()
        leadingTabsToSpaces(4)
        endWithNewline()
    }
}

dependencies {
    // src/main: el "framework" de pruebas (screens, api, tasks, questions)
    implementation(platform(libs.serenity.bom))
    implementation(libs.serenity.core)
    implementation(libs.serenity.screenplay)
    implementation(libs.serenity.screenplay.webdriver)
    implementation(libs.serenity.rest.assured)

    // src/test: features, step definitions, runner y tests de arquitectura
    testImplementation(platform(libs.junit.bom))
    testImplementation(platform(libs.cucumber.bom))
    testImplementation(libs.serenity.cucumber)
    testImplementation(libs.cucumber.java)
    testImplementation(libs.cucumber.junit.platform.engine)
    testImplementation(libs.junit.jupiter)
    testImplementation(libs.junit.platform.suite)
    testImplementation(libs.assertj.core)
    testImplementation(libs.archunit.junit5)
    testRuntimeOnly(libs.junit.platform.launcher)
    testRuntimeOnly(libs.slf4j.simple)
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
    options.compilerArgs.addAll(listOf("-parameters", "-Xlint:deprecation"))
}

// Propiedades que se pueden pasar por línea de comandos: ./gradlew e2eTest -Dcucumber.filter.tags=@api
val forwardedProperties = listOf(
    "environment", "cucumber.filter.tags", "headless.mode", "webdriver.driver",
    "saucedemo.password", "restful.booker.url", "restful.booker.username", "restful.booker.password"
)

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
    forwardedProperties.forEach { key ->
        System.getProperty(key)?.let { systemProperty(key, it) }
    }
    testLogging {
        events("passed", "skipped", "failed")
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
    }
}

// Tests de arquitectura: no necesitan navegador ni red.
tasks.test {
    description = "Ejecuta los tests de arquitectura y de configuración (sin navegador ni red)."
    useJUnitPlatform { excludeEngines("junit-platform-suite", "cucumber") }
}

// Escenarios Cucumber de punta a punta (web con Chrome y API contra Restful-Booker).
tasks.register<Test>("e2eTest") {
    description = "Ejecuta los escenarios Cucumber (requiere Chrome y acceso a internet)."
    group = "verification"
    testClassesDirs = sourceSets.test.get().output.classesDirs
    classpath = sourceSets.test.get().runtimeClasspath
    useJUnitPlatform { includeEngines("junit-platform-suite") }
    outputs.upToDateWhen { false }
    // Muestra en el log lo que imprime el hook de diagnóstico cuando falla un escenario web.
    testLogging.showStandardStreams = true
    // Borra resultados de Serenity de ejecuciones anteriores para que el informe solo muestre esta.
    doFirst { delete(layout.projectDirectory.dir("target/site/serenity")) }
    finalizedBy(tasks.named("aggregate"))
}

// El informe se regenera siempre (si no, Gradle puede dejar un HTML antiguo marcado como UP-TO-DATE).
tasks.named("aggregate") {
    outputs.upToDateWhen { false }
}
