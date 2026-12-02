package com.adso.pom.tests;

import com.adso.pom.pages.BibliotecaPage;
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
 * TEST CLASS: BibliotecaTest
 * Prueba E2E en modo Headless sobre el proyecto formativo BiblioADSO (lab-7-biblioteca).
 */
public class BibliotecaTest {

    private WebDriver driver;
    private BibliotecaPage bibliotecaPage;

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

        String baseUrl = System.getProperty("app.url", "http://127.0.0.1:8000");
        driver.get(baseUrl);

        bibliotecaPage = new BibliotecaPage(driver);
    }

    @Test
    @DisplayName("CP01 - Verificación de Inicio y Acceso al Panel Admin de BiblioADSO")
    public void testInicioYNavegacionAdmin() {
        System.out.println("Ejecutando prueba E2E sobre BiblioADSO en modo Headless...");

        String titulo = bibliotecaPage.obtenerTituloPrincipal();
        System.out.println("Título encontrado en inicio: \"" + titulo + "\"");

        assertTrue(titulo.contains("BiblioADSO"),
                "LA PRUEBA FALLÓ: El título principal de BiblioADSO no fue el esperado.");

        assertTrue(bibliotecaPage.existeEnlaceApiLibros(),
                "LA PRUEBA FALLÓ: No se encontró el enlace a /api/libros/.");

        bibliotecaPage.irAPanelAdmin();
        assertTrue(bibliotecaPage.estaVisibleFormularioLoginAdmin(),
                "LA PRUEBA FALLÓ: No cargó el formulario de inicio de sesión de Django Admin.");

        System.out.println("PRUEBA PASÓ: Flujo E2E de BiblioADSO verificado correctamente.");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            System.out.println("Cerrando sesión de Chrome Headless...");
            driver.quit();
        }
    }
}
