# serenity-cucumber-testing

[![CI](https://github.com/danielcorrea96/serenity-cucumber-testing/actions/workflows/ci.yml/badge.svg)](https://github.com/danielcorrea96/serenity-cucumber-testing/actions/workflows/ci.yml)

Automatización **BDD en Java 21** con **Serenity BDD 5**, **Cucumber** (Gherkin en español), **Screenplay**, **Selenium** para la web y **RestAssured** para la API.

Sitios bajo prueba (ambos públicos y hechos para practicar):
- **Web:** [SauceDemo](https://www.saucedemo.com): login, catálogo, carrito y checkout.
- **API:** [Restful-Booker](https://restful-booker.herokuapp.com): reservas con CRUD y autenticación por token.

## Qué demuestra
- Escenarios Gherkin en español que se leen como comportamiento del usuario, con `Antecedentes`, `Esquema del escenario` y etiquetas (`@web`, `@api`, `@smoke`, `@regression`).
- **Screenplay** con capas separadas: `screens` (localizadores), `api` (clientes RestAssured), `tasks` y `questions`.
- **Serenity Rest**: cada llamada de RestAssured queda en el informe con petición y respuesta.
- Capa `src/main` (el framework) separada de la capa `src/test` (features, steps, runner): las aserciones viven solo en los steps.
- Tests de arquitectura (ArchUnit) y formato (Spotless) en CI, sin navegador ni red.
- Informe de Serenity como artefacto de cada ejecución en GitHub Actions.
- Convenciones en [docs/CONVENTIONS.md](docs/CONVENTIONS.md).

## Stack
| Componente | Versión |
|---|---|
| Java | 21 (toolchain de Gradle) |
| Gradle | 9.9 (Kotlin DSL + version catalog) |
| Serenity BDD (Screenplay, Cucumber, Rest) | 5.4 |
| Cucumber | 8.0 |
| JUnit Platform | 6.1 |

## Estructura
```
src/main/java/io/github/danielcorrea96/serenitycucumber/   # el framework de pruebas
├── config/      # TestConfig: URLs y credenciales de demostración
├── screens/     # Page objects: Target con los localizadores
├── api/         # Cliente de Restful-Booker con RestAssured
├── tasks/       # Acciones de negocio
└── questions/   # Lo que el actor consulta
src/test/
├── java/.../stepdefinitions/   # Frases Gherkin + aserciones
├── java/.../runners/           # CucumberSuite (JUnit Platform Suite)
├── java/.../architecture/      # Reglas ArchUnit
└── resources/
    ├── features/web/           # login, carrito, checkout
    ├── features/api/           # reservas
    └── serenity.conf
```

Un escenario se lee así:

```gherkin
@smoke
Escenario: Compra completa
  Cuando Luis hace el checkout con nombre "Luis", apellido "Gomez" y código postal "110111"
  Entonces Luis ve el subtotal "Item total: $39.98"
  Cuando Luis finaliza la compra
  Entonces Luis ve la confirmación "Thank you for your order!"
```

## Cómo ejecutarlo
Requisitos: JDK 21 y Chrome instalado (Selenium Manager descarga el driver).

```bash
./gradlew spotlessCheck test           # formato y arquitectura (sin navegador ni red)
./gradlew e2eTest                      # todos los escenarios; abre Chrome
./gradlew e2eTest -Denvironment=ci     # Chrome sin interfaz
./gradlew e2eTest -Dcucumber.filter.tags="@api"            # solo API
./gradlew e2eTest -Dcucumber.filter.tags="@web and @smoke" # solo los smoke de web
```

El informe queda en `target/site/serenity/index.html`.

## Licencia
Uso libre para aprendizaje y portafolio.
