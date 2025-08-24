package com.websolutions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class WebSolutionsTest {

    public static void main(String[] args) {
        // --- 1. CONFIGURACIÓN INICIAL ---
        System.out.println("Iniciando la prueba de automatización con Maven...");

        // Configura la ruta del ejecutable del driver del navegador.
        // ¡Importante!: Asegúrate de que esta ruta sea la correcta para tu sistema.
        System.setProperty("webdriver.chrome.driver", "chromedriver/chromedriver");

        // Inicializa una nueva instancia del navegador Chrome.
        WebDriver driver = new ChromeDriver();

        // Configura un tiempo de espera implícito.
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        try {
            // --- 2. NAVEGACIÓN E INTERACCIÓN ---

            // Navega a la URL de la página de ejemplo.
            driver.get("https://www.saucedemo.com/");
            System.out.println("Navegando a la página de formulario...");


            // Manipulación del campo de texto usando By.id.
            WebElement nombreInput = driver.findElement(By.id("user-name"));
            nombreInput.sendKeys("visual_user");
            WebElement apellidoInput = driver.findElement(By.id("password"));
            apellidoInput.sendKeys("secret_sauce");
            System.out.println("-> Texto ingresado en 'usuario-cotraseña'.");
            WebElement loginBoton = driver.findElement(By.id("login-button"));
            loginBoton.click();
            System.out.println("sesion iniciada correctamente");



            // Manipulación del menú desplegable usando By.cssSelector.
            WebElement dropdownElement = driver.findElement(By.cssSelector(".product_sort_container"));
            Select filtroSelect = new Select(dropdownElement);
            filtroSelect.selectByVisibleText("Price (low to high)");
            System.out.println("-> Opción high to high.");

            // Manipulación del botón usando By.xpath.
            WebElement boton = driver.findElement(By.xpath("//*[@data-test='add-to-cart-sauce-labs-bike-light']"));
            boton.click();
            System.out.println("-> Botón 'add to cart' presionado.");

            // --- 3. VERIFICACIÓN DEL RESULTADO ---
            // Espera a que el texto del elemento cambie a "Remove"
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.textToBePresentInElement(boton, "Remove"));
            String textoFinal = boton.getText();
            System.out.println("Texto final del botón: " + textoFinal);

            if (textoFinal.equals("Remove")) {
                System.out.println("✅ PRUEBA EXITOSA: El mensaje de éxito es el esperado.");
            } else {
                System.out.println("❌ PRUEBA FALLIDA: Mensaje inesperado: " + textoFinal);
            }

        } catch (Exception e) {
            System.err.println("🚨 ERROR: Ocurrió un problema: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // --- 4. CIERRE DEL NAVEGADOR ---
            driver.quit();
            System.out.println("Prueba finalizada.");
        }
    }
}