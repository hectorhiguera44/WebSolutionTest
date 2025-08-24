# WebSolutionsTest: Proyecto de Automatización de Pruebas con Maven

## Descripción

Este proyecto automatiza una prueba web utilizando Selenium y la gestión de dependencias de Maven.

## Requisitos Previos

- **Java JDK 8 o superior** instalado.
- **Apache Maven** instalado y configurado en tu `PATH`.
- **Google Chrome** instalado.
- **ChromeDriver** compatible con tu versión de Chrome.

## Configuración y Ejecución

1.  **Clonar o descargar el proyecto:**
    Copia los archivos a una carpeta local.

2.  **Descargar ChromeDriver:**
    -   Ve a la [página de descargas de ChromeDriver](https://chromedriver.chromium.org/downloads) y descarga el ejecutable que coincida con la versión de tu navegador Chrome.
    -   Colócalo en la carpeta `chromedriver/`.

3.  **Compilar y ejecutar la prueba:**
    Abre una terminal en la carpeta raíz del proyecto (`WebSolutionsTest`) y usa los siguientes comandos de Maven.

    -   **Para compilar y descargar las dependencias:**
        Este comando lee el `pom.xml`, descarga Selenium y compila tu código.
        ```bash
        mvn clean install
        ```

    -   **Para ejecutar la prueba:**
        Este comando ejecuta el método `main` de la clase `WebSolutionsTest`.
        ```bash
        mvn exec:java -Dexec.mainClass="com.websolutions.WebSolutionsTest"
        ```

    El navegador se abrirá automáticamente y la prueba se ejecutará.