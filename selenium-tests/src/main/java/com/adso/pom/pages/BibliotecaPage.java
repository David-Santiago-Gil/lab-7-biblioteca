package com.adso.pom.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * PAGE OBJECT: BibliotecaPage
 * Representa la página principal y navegación al panel administrativo
 * del proyecto BiblioADSO (lab-7-biblioteca).
 */
public class BibliotecaPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By lblTitulo = By.tagName("h1");
    private final By linkApiLibros = By.cssSelector("a[href='/api/libros/']");
    private final By linkAdmin = By.cssSelector("a[href='/admin/']");
    private final By inputAdminUsername = By.id("id_username");

    public BibliotecaPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public String obtenerTituloPrincipal() {
        WebElement titulo = wait.until(ExpectedConditions.visibilityOfElementLocated(lblTitulo));
        return titulo.getText();
    }

    public boolean existeEnlaceApiLibros() {
        WebElement enlace = wait.until(ExpectedConditions.visibilityOfElementLocated(linkApiLibros));
        return enlace.isDisplayed();
    }

    public void irAPanelAdmin() {
        WebElement enlace = wait.until(ExpectedConditions.elementToBeClickable(linkAdmin));
        enlace.click();
    }

    public boolean estaVisibleFormularioLoginAdmin() {
        WebElement campoUsuario = wait.until(ExpectedConditions.visibilityOfElementLocated(inputAdminUsername));
        return campoUsuario.isDisplayed();
    }
}
