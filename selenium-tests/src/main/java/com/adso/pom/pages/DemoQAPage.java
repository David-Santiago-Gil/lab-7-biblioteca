package com.adso.pom.pages;

// =========================================================================================
// IMPORTACIONES DE LIBRERÍAS DE SELENIUM Y JAVA
// =========================================================================================
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Duration;

/**
 * =========================================================================================
 * CLASE DE PÁGINA (PAGE OBJECT): DemoQAPage
 * =========================================================================================
 * Representa la pantalla del formulario de práctica de DemoQA
 * (https://demoqa.com/automation-practice-form).
 * Aplica el patrón POM encapsulando los localizadores y métodos de acción.
 * =========================================================================================
 */
public class DemoQAPage {

    // =====================================================================================
    // MÓDULO 1: VARIABLES DE CONTROL Y CONTROLADOR WEB
    // =====================================================================================
    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;

    // =====================================================================================
    // MÓDULO 2: LOCALIZADORES DOM (Atributos Privados By)
    // =====================================================================================
    // Cajas de texto
    private By txtFirstName = By.id("firstName");
    private By txtLastName = By.id("lastName");
    private By txtUserEmail = By.id("userEmail");
    private By txtUserNumber = By.id("userNumber");
    private By txtCurrentAddress = By.id("currentAddress");

    // Género (Radio buttons)
    private By rdoGenderMale = By.xpath("//label[@for='gender-radio-1']");
    private By rdoGenderFemale = By.xpath("//label[@for='gender-radio-2']");
    private By rdoGenderOther = By.xpath("//label[@for='gender-radio-3']");

    // Fecha de nacimiento (Datepicker)
    private By txtDateOfBirth = By.id("dateOfBirthInput");
    private By selectMonth = By.className("react-datepicker__month-select");
    private By selectYear = By.className("react-datepicker__year-select");

    // Materias (React-Select)
    private By inputSubjects = By.id("subjectsInput");

    // Pasatiempos (Checkboxes)
    private By chkHobbySports = By.xpath("//label[@for='hobbies-checkbox-1']");
    private By chkHobbyReading = By.xpath("//label[@for='hobbies-checkbox-2']");
    private By chkHobbyMusic = By.xpath("//label[@for='hobbies-checkbox-3']");

    // Carga de archivo
    private By inputUploadPicture = By.id("uploadPicture");

    // Estado y Ciudad (React-Select)
    private By inputState = By.id("react-select-3-input");
    private By inputCity = By.id("react-select-4-input");

    // Formulario y botón de envío
    private By formUser = By.id("userForm");
    private By btnSubmit = By.id("submit");

    // Modal de confirmación
    private By modalTitle = By.id("example-modal-sizes-title-lg");

    // =====================================================================================
    // MÓDULO 3: CONSTRUCTOR
    // =====================================================================================
    public DemoQAPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.js = (JavascriptExecutor) driver;
    }

    /**
     * Oculta anuncios o footer que puedan tapar los elementos en DemoQA.
     */
    private void ocultarBanners() {
        try {
            js.executeScript("if(document.getElementById('fixedban')) document.getElementById('fixedban').style.display='none';"
                    + "if(document.querySelector('footer')) document.querySelector('footer').style.display='none';");
        } catch (Exception ignored) {
        }
    }

    // =====================================================================================
    // MÓDULO 4: MÉTODOS DE ACCIÓN E INTERACCIÓN
    // =====================================================================================

    /**
     * Diligencia los campos principales de texto.
     */
    public void ingresarDatos(String firstName, String lastName, String email, String mobile, String address) {
        ocultarBanners();
        if (firstName != null && !firstName.isEmpty()) {
            WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(txtFirstName));
            input.clear();
            input.sendKeys(firstName);
        }
        if (lastName != null && !lastName.isEmpty()) {
            driver.findElement(txtLastName).sendKeys(lastName);
        }
        if (email != null && !email.isEmpty()) {
            driver.findElement(txtUserEmail).sendKeys(email);
        }
        if (mobile != null && !mobile.isEmpty()) {
            driver.findElement(txtUserNumber).sendKeys(mobile);
        }
        if (address != null && !address.isEmpty()) {
            driver.findElement(txtCurrentAddress).sendKeys(address);
        }
    }

    /**
     * Selecciona la opción de género deseada.
     */
    public void seleccionarGenero(String genero) {
        By localizador = rdoGenderMale;
        if ("Female".equalsIgnoreCase(genero) || "Femenino".equalsIgnoreCase(genero)) {
            localizador = rdoGenderFemale;
        } else if ("Other".equalsIgnoreCase(genero) || "Otro".equalsIgnoreCase(genero)) {
            localizador = rdoGenderOther;
        }
        WebElement radio = wait.until(ExpectedConditions.elementToBeClickable(localizador));
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", radio);
        radio.click();
    }

    /**
     * Configura la fecha de nacimiento en el calendario.
     */
    public void seleccionarFechaNacimiento(String dia, String mes, String anio) {
        ocultarBanners();
        WebElement campoFecha = driver.findElement(txtDateOfBirth);
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", campoFecha);
        campoFecha.click();

        new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(selectMonth))).selectByVisibleText(mes);
        new Select(driver.findElement(selectYear)).selectByVisibleText(anio);

        String diaFormateado = String.format("%03d", Integer.parseInt(dia));
        By diaLocator = By.xpath("//div[contains(@class,'react-datepicker__day--" + diaFormateado + "') and not(contains(@class,'react-datepicker__day--outside-month'))]");
        wait.until(ExpectedConditions.elementToBeClickable(diaLocator)).click();
    }

    /**
     * Ingresa la materia o asignatura y presiona ENTER.
     */
    public void seleccionarSubject(String subject) {
        WebElement input = driver.findElement(inputSubjects);
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", input);
        input.sendKeys(subject);
        input.sendKeys(Keys.ENTER);
    }

    /**
     * Marca los pasatiempos seleccionados.
     */
    public void seleccionarHobbies(boolean sports, boolean reading, boolean music) {
        ocultarBanners();
        if (sports) {
            WebElement el = driver.findElement(chkHobbySports);
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", el);
            el.click();
        }
        if (reading) {
            WebElement el = driver.findElement(chkHobbyReading);
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", el);
            el.click();
        }
        if (music) {
            WebElement el = driver.findElement(chkHobbyMusic);
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", el);
            el.click();
        }
    }

    /**
     * Crea un archivo local de evidencia si no existe y lo envía al input de tipo file.
     */
    public void subirArchivo() {
        File archivo = new File("evidencia_estudiante.txt");
        if (!archivo.exists()) {
            try (FileWriter writer = new FileWriter(archivo)) {
                writer.write("Evidencia de prueba automatizada GAES - ADSO SENA");
            } catch (IOException ignored) {
            }
        }
        driver.findElement(inputUploadPicture).sendKeys(archivo.getAbsolutePath());
    }

    /**
     * Selecciona el estado y la ciudad dependiente.
     */
    public void seleccionarEstadoYCiudad(String estado, String ciudad) {
        WebElement elEstado = driver.findElement(inputState);
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", elEstado);
        elEstado.sendKeys(estado);
        elEstado.sendKeys(Keys.ENTER);

        WebElement elCiudad = driver.findElement(inputCity);
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", elCiudad);
        elCiudad.sendKeys(ciudad);
        elCiudad.sendKeys(Keys.ENTER);
    }

    /**
     * Envía el formulario haciendo clic en el botón Submit.
     */
    public void enviarFormulario() {
        ocultarBanners();
        WebElement boton = driver.findElement(btnSubmit);
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", boton);
        js.executeScript("arguments[0].click();", boton);
        try {
            Thread.sleep(400); // Breve espera para que React aplique estilos o modal
        } catch (InterruptedException ignored) {
        }
    }

    // =====================================================================================
    // MÓDULO 5: OBTENCIÓN DE RESULTADOS Y VALIDACIONES
    // =====================================================================================

    /**
     * Comprueba si la ventana modal de confirmación se abrió en pantalla.
     */
    public boolean isModalPresent() {
        try {
            return new WebDriverWait(driver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.visibilityOfElementLocated(modalTitle))
                    .isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * Obtiene el título del modal emergente tras un registro exitoso.
     */
    public String obtenerTituloModal() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(modalTitle)).getText();
    }

    /**
     * Obtiene la clase CSS de validación del formulario ('was-validated' en caso de error).
     */
    public String obtenerClaseValidacionFormulario() {
        String clases = driver.findElement(formUser).getAttribute("class");
        return (clases != null && clases.contains("was-validated")) ? "was-validated" : "";
    }

    /**
     * Imprime en la consola qué campos obligatorios quedaron vacíos.
     */
    public void imprimirDiagnosticoCamposVacios() {
        System.out.println(">> Verificando campos obligatorios faltantes:");
        if (driver.findElement(txtFirstName).getAttribute("value").trim().isEmpty()) {
            System.out.println("   [!] Dejaste vacío el campo: 'First Name'");
        }
        if (driver.findElement(txtLastName).getAttribute("value").trim().isEmpty()) {
            System.out.println("   [!] Dejaste vacío el campo: 'Last Name'");
        }
        boolean tieneGenero = (Boolean) js.executeScript("return document.querySelector('input[name=gender]:checked') !== null;");
        if (!tieneGenero) {
            System.out.println("   [!] No seleccionaste ninguna opción en: 'Gender'");
        }
        if (driver.findElement(txtUserNumber).getAttribute("value").trim().isEmpty()) {
            System.out.println("   [!] Dejaste vacío el campo: 'Mobile Number'");
        }
    }
}
