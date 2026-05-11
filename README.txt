PROYECTO AUTOMATIZACIÓN E2E - SAUCEDEMO

============================================================
1. DESCRIPCIÓN
============================================================

Proyecto de automatización E2E desarrollado sobre la página:

https://www.saucedemo.com/

El framework automatiza el flujo completo de compra:

- Login
- Agregar productos al carrito
- Visualizar carrito
- Completar checkout
- Validar compra exitosa

La automatización fue implementada utilizando:

- Serenity BDD
- Screenplay Pattern
- Selenium WebDriver
- Cucumber
- Maven


============================================================
2. TECNOLOGÍAS UTILIZADAS
============================================================

- Java 11
- Maven 3.9+
- Serenity BDD 3.9.8
- Selenium WebDriver
- Cucumber
- Screenplay Pattern
- JUnit 4
- WebDriverManager


============================================================
3. ARQUITECTURA IMPLEMENTADA
============================================================

El proyecto implementa el patrón Screenplay.

Screenplay permite:

- Separación de responsabilidades
- Mayor mantenibilidad
- Reutilización de componentes
- Escalabilidad del framework
- Mejor legibilidad del código

La automatización se divide en:

- Tasks
- Questions
- UserInterfaces
- StepDefinitions
- Runners
- Constants
- Utils


============================================================
4. ESTRUCTURA DEL PROYECTO
============================================================

src
 └── test
      ├── java
      │    └── com.reto.automation
      │
      │          ├── constants
      │          │     └── Credentials.java
      │
      │          ├── interactions
      │
      │          ├── questions
      │          │     └── ValidatePurchase.java
      │
      │          ├── runners
      │          │     └── PurchaseRunner.java
      │
      │          ├── stepdefinitions
      │          │     └── PurchaseStepDefinition.java
      │
      │          ├── tasks
      │          │     ├── AddProducts.java
      │          │     ├── Checkout.java
      │          │     ├── Login.java
      │          │     └── OpenSauceDemo.java
      │
      │          ├── userinterfaces
      │          │     ├── CheckoutPage.java
      │          │     ├── LoginPage.java
      │          │     └── ProductsPage.java
      │
      │          └── utils
      │                └── DriverConfiguration.java
      │
      └── resources
            ├── features
            │     └── compra.feature
            │
            └── serenity.conf


============================================================
5. EXPLICACIÓN DE LA ESTRUCTURA
============================================================

------------------------------------------------------------
5.1 constants
------------------------------------------------------------

Contiene constantes reutilizables dentro del proyecto.

Ejemplo:
- credenciales
- URLs
- mensajes esperados
- datos de prueba

Archivo:
Credentials.java

Objetivo:
Centralizar información reutilizable y evitar hardcodeo.


------------------------------------------------------------
5.2 interactions
------------------------------------------------------------

Contiene interacciones reutilizables y personalizadas.

Ejemplos:
- scroll
- hover
- JavaScript click
- waits personalizados
- manejo de ventanas

Actualmente la carpeta se encuentra preparada para futuras
implementaciones.


------------------------------------------------------------
5.3 questions
------------------------------------------------------------

Contiene validaciones y consultas realizadas por el actor.

Archivo:
ValidatePurchase.java

Responsabilidad:
Obtener información de la aplicación para validarla posteriormente.

Ejemplo:
- textos
- estados
- mensajes
- visibilidad de elementos


------------------------------------------------------------
5.4 runners
------------------------------------------------------------

Contiene las clases encargadas de ejecutar los escenarios.

Archivo:
PurchaseRunner.java

Responsabilidad:
- ejecutar features
- conectar Cucumber
- configurar ejecución


------------------------------------------------------------
5.5 stepdefinitions
------------------------------------------------------------

Contiene la implementación de los pasos Gherkin.

Archivo:
PurchaseStepDefinition.java

Responsabilidad:
Relacionar los pasos del feature con Tasks y Questions.


------------------------------------------------------------
5.6 tasks
------------------------------------------------------------

Contiene las acciones principales del usuario.

Archivos:
- Login.java
- AddProducts.java
- Checkout.java
- OpenSauceDemo.java

Responsabilidad:
Representar actividades funcionales del usuario.

Ejemplos:
- iniciar sesión
- comprar productos
- completar formularios


------------------------------------------------------------
5.7 userinterfaces
------------------------------------------------------------

Contiene los localizadores de elementos web.

Archivos:
- LoginPage.java
- ProductsPage.java
- CheckoutPage.java

Responsabilidad:
Centralizar los elementos de interfaz utilizados por las Tasks.

Ejemplos:
- botones
- inputs
- labels
- links


------------------------------------------------------------
5.8 utils
------------------------------------------------------------

Contiene configuraciones y utilidades reutilizables.

Archivo:
DriverConfiguration.java

Responsabilidad:
Gestionar configuraciones auxiliares del framework.


------------------------------------------------------------
5.9 features
------------------------------------------------------------

Contiene los escenarios escritos en lenguaje Gherkin.

Archivo:
compra.feature

Responsabilidad:
Definir el comportamiento funcional esperado.


------------------------------------------------------------
5.10 serenity.conf
------------------------------------------------------------

Archivo de configuración de Serenity.

Responsabilidad:
- configurar navegador
- parámetros de ejecución
- configuración general del framework


============================================================
6. PRE-REQUISITOS
============================================================

Instalar:

- Java 11
- Maven 3.9+
- Google Chrome actualizado
- IntelliJ IDEA (opcional)


============================================================
7. EJECUCIÓN DEL PROYECTO
============================================================

1. Clonar el repositorio:

git clone URL_DEL_REPOSITORIO

2. Ingresar al proyecto

3. Ejecutar desde terminal:

mvn clean verify


============================================================
8. REPORTE SERENITY
============================================================

El reporte se genera automáticamente en:

target/site/serenity/index.html


============================================================
9. RESULTADO ESPERADO
============================================================

La automatización debe:

- Abrir SauceDemo
- Iniciar sesión
- Agregar productos al carrito
- Completar checkout
- Finalizar compra exitosamente

Mensaje esperado:

THANK YOU FOR YOUR ORDER


============================================================
10. CONCLUSIONES
============================================================

- Se automatizó exitosamente el flujo E2E de compra.
- Se implementó Serenity BDD con patrón Screenplay.
- Se utilizaron buenas prácticas de automatización.
- La arquitectura permite escalabilidad y mantenibilidad.
- El framework puede ampliarse para futuras pruebas.


============================================================
11. AUTOR
Ing. Yeiny Aguilera
============================================================

Proyecto desarrollado como ejercicio técnico de automatización QA.
