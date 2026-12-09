# Convenciones — serenity-cucumber-testing

> **Fuente única de verdad** de las reglas de este proyecto. `CLAUDE.md` solo apunta aquí.
> Cambiar una regla = editar este archivo (y, si está automatizada, su comprobación).

## 1. Lenguaje y estilo
- Java 21 (toolchain de Gradle). Gradle con Kotlin DSL; **todas las versiones en `gradle/libs.versions.toml`**.
- Nombres de código en inglés: paquetes en minúscula, clases `PascalCase`, métodos y variables
  `camelCase`, constantes `UPPER_SNAKE_CASE`. Documentación, comentarios, `@Step` y archivos `.feature`
  (`# language: es`) en español.
- Un tipo público por fichero. Clases de utilidades `final` con constructor privado.
- `Locale.ROOT` en todo `toUpperCase` / `toLowerCase`.
- Formato: 4 espacios, UTF-8, LF (`.editorconfig`). Imports ordenados y sin imports sin usar.

### Qué verifica cada herramienta
| Regla | Comprobación |
|---|---|
| Imports ordenados, sin imports sin usar, sin espacios finales | `./gradlew spotlessCheck` (`spotlessApply` lo corrige) |
| Capas solo hacia abajo | `ArchitectureTest.layers_only_depend_downwards` |
| Localizadores (`By`) solo en `screens/` | `ArchitectureTest.locators_only_in_screens` |
| RestAssured / SerenityRest solo en `api/` (y en `questions/` para leer la respuesta) | `ArchitectureTest.restassured_only_in_api_and_questions` |
| Prohibido `Thread.sleep` | `ArchitectureTest.no_thread_sleep` |
| Aserciones (AssertJ, Hamcrest, JUnit) solo en `stepdefinitions/` | `ArchitectureTest.no_assertions_outside_stepdefinitions` |
| Las Questions y las Tasks no verifican | `ArchitectureTest.questions_do_not_assert`, `tasks_do_not_assert` |
| Sin deprecaciones nuevas | `-Xlint:deprecation` en la compilación |

Todo lo anterior corre con `./gradlew spotlessCheck test` (sin navegador ni red) y en el job
"Formato y arquitectura" de CI.

## 2. Arquitectura: capa `src/main` y capa `src/test`
**`src/main/java`** es el "framework" de pruebas: no contiene ni un test ni una aserción.
```
config  <  screens / api  <  tasks / questions
```
| Paquete | Contiene | No contiene |
|---|---|---|
| `config/` | Lectura de configuración (`TestConfig`) | Lógica de tests |
| `screens/` | Page objects: `Target` con los localizadores de una pantalla | Acciones ni verificaciones |
| `api/` | Clientes HTTP con RestAssured (`SerenityRest.given()`) y sus datos (`Booking`) | Aserciones |
| `tasks/` | Acciones con significado de negocio (iniciar sesión, crear una reserva) | Aserciones |
| `questions/` | Lo que el actor consulta (texto, contador, último código HTTP) | Aserciones |

**`src/test`** es lo que se ejecuta:
| Ubicación | Contiene |
|---|---|
| `java/.../stepdefinitions/` | Frases Gherkin enlazadas a Tasks y Questions; **aquí van las aserciones** (`seeThat`) |
| `java/.../runners/` | `CucumberSuite` (JUnit Platform Suite + reporter de Serenity) |
| `java/.../architecture/` | Reglas de ArchUnit |
| `resources/features/{web,api}/` | Escenarios Gherkin en español |
| `resources/serenity.conf` | Navegador, URLs y perfiles `environments` |

- Una screen = una pantalla. Para elementos parametrizados, la screen expone un método que devuelve un
  `Target` (`InventoryScreen.addButtonOf("Sauce Labs Backpack")`); el step no construye localizadores.
- Una task = una acción de negocio, con factoría estática de nombre legible (`LoginAs.user(...)`) creada con
  `Tasks.instrumented` para que el paso salga en el informe con su `@Step`.
- **Reutilizar antes de crear:** buscar en `screens/`, `tasks/`, `questions/` y `api/` antes de añadir una clase.

## 3. Gherkin
- Escribir en español (`# language: es`), desde el punto de vista del usuario: sin selectores, URLs ni códigos de
  implementación en los pasos (el código HTTP sí es parte del comportamiento de una API y puede aparecer).
- Una `Característica` por archivo, un comportamiento por `Escenario`. Datos que varían → `Esquema del escenario`.
- Etiquetas obligatorias: `@web` o `@api` en la característica, y `@smoke` o `@regression` en cada escenario.
  Filtrar con `-Dcucumber.filter.tags="@api and @smoke"`.
- Actores con nombre propio (`Ana`, `Luis`, `Bruno`): el parámetro `{actor}` resuelve el actor de Screenplay.
- Los pasos se redactan de modo que se reutilicen: antes de crear una frase nueva, buscar una existente.

## 4. Localizadores y esperas
- Orden de preferencia: `[data-test='...']` > `#id` > CSS corto por clase. Prohibido XPath con índices o rutas absolutas.
- **Prohibido `Thread.sleep`**: las esperas implícitas de Serenity cubren la carga de elementos.

## 5. Configuración y secretos
- Prioridad: `-Dpropiedad` > variable de entorno > bloque `environments` de `serenity.conf` > valor por defecto.
- Perfiles: `-Denvironment=ci` activa Chrome sin interfaz.
- Los sitios de práctica (SauceDemo, Restful-Booker) publican sus usuarios y contraseñas de demostración; aun así
  se leen de `TestConfig` y se pueden sobrescribir con `-Dsaucedemo.password` o `-Drestful.booker.password`.
  Nunca subir credenciales reales, `.env` ni rutas locales.

## 6. Git y CI
- Commits con Conventional Commits (`feat:`, `fix:`, `ci:`, `docs:`, `chore:`), en español.
- Ramas cortas y PR a `main`; CI en verde (formato, arquitectura y escenarios E2E) antes del merge.
- Los sitios externos pueden caerse: si un escenario falla por el sitio y no por el código, anotarlo en el PR en
  lugar de desactivar el test.
