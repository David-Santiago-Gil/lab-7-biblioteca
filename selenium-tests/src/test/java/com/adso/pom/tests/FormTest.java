package com.adso.pom.tests;

import com.adso.pom.pages.FormPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * TEST CLASS: FormTest
 * Responsabilidad: Definir los casos de prueba, orquestar el flujo
 * mediante la clase de página y ejecutar ASERCIONES con JUnit 5 en modo Headless.
 */
public class FormTest {

    private WebDriver driver;
    private FormPage formPage;

    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();

        // Si se ejecuta dentro del contenedor Linux (Jenkins/Docker), usa Chromium del sistema
        File chromiumLinux = new File("/usr/bin/chromium");
        if (chromiumLinux.exists()) {
            options.setBinary("/usr/bin/chromium");
            System.setProperty("webdriver.chrome.driver", "/usr/bin/chromedriver");
        } else {
            WebDriverManager.chromedriver().setup();
        }

        // Banderas obligatorias para ejecución desatendida (Headless) en servidores CI
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--remote-allow-origins=*");

        driver = new ChromeDriver(options);
        driver.get("https://formy-project.herokuapp.com/form");

        // Instanciar el Page Object pasando el driver activo
        formPage = new FormPage(driver);
    }

    @Test
    @DisplayName("CP01 - Diligenciamiento Exitoso de Formulario Web (Formy)")
    public void testDiligenciamientoExitoso() throws InterruptedException {
        System.out.println("Ejecutando CP01 con Patrón POM en modo Headless...");

        // 1. Ejecución del flujo mediante métodos del Page Object
        formPage.ingresarNombreCompleto("David", "Gil");
        formPage.ingresarCargo("Analista QA ADSO");
        formPage.seleccionarNivelEducativo();
        formPage.seleccionarGenero();
        formPage.seleccionarExperiencia("2-4");
        formPage.ingresarFecha("10/27/2026");

        // 2. Enviar formulario
        formPage.enviarFormulario();

        // 3. Obtener respuesta para la aserción
        String mensajeObtenido = formPage.obtenerMensajeConfirmacion();
        System.out.println("Mensaje devuelto por la interfaz: \"" + mensajeObtenido + "\"");

        // 4. ASERCIÓN JUNIT 5: Validar que el mensaje de éxito contenga la palabra clave
        assertTrue(mensajeObtenido.contains("palabra_inexistente"),
                "LA PRUEBA FALLÓ: El mensaje de confirmación no fue el esperado.");

        System.out.println("PRUEBA PASÓ: Aserción verificada correctamente.");
        Thread.sleep(1000);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            System.out.println("Cerrando sesión de Chrome Headless...");
            driver.quit();
        }
    }
}
