package com.adso.pom.pages;

// =========================================================================================
// IMPORTACIONES DE LIBRERÍAS DE SELENIUM Y JAVA
// =========================================================================================
import org.openqa.selenium.By;                   // Permite definir la estrategia de búsqueda de elementos (id, xpath, name, etc.)
import org.openqa.selenium.WebDriver;            // Interfaz principal que controla y comanda el navegador web
import org.openqa.selenium.WebElement;           // Representa cualquier elemento interactivo en el HTML de la página
import org.openqa.selenium.support.ui.ExpectedConditions; // Condiciones esperadas para sincronización (visibilidad, clickeabilidad)
import org.openqa.selenium.support.ui.Select;    // Clase especializada de Selenium para manipular listas desplegables <select>
import org.openqa.selenium.support.ui.WebDriverWait; // Gestor de esperas explícitas para evitar fallos por asincronía
import java.time.Duration;                       // Clase de Java para definir unidades de tiempo (ej. segundos)

/**
 * =========================================================================================
 * CLASE DE PÁGINA (PAGE OBJECT): FormPage
 * =========================================================================================
 * ¿QUÉ ES Y PARA QUÉ SIRVE?:
 * Representa la pantalla del formulario web "Formy" (https://formy-project.herokuapp.com/form).
 * En el patrón POM (Page Object Model), esta clase tiene la responsabilidad ÚNICA de:
 *  1. Almacenar los localizadores (By) de todos los campos, botones y alertas de la página.
 *  2. Ofrecer métodos públicos reutilizables que simulan las acciones del usuario.
 * 
 * ¿DE DÓNDE SE LLAMA?:
 * Es instanciada y utilizada por 'FormTest.java' en la carpeta de pruebas (src/test/java).
 * =========================================================================================
 */
public class FormPage {

    // =====================================================================================
    // MÓDULO 1: VARIABLES DE CONTROL Y CONTROLADOR WEB
    // =====================================================================================
    // 'driver': Recibe la instancia del navegador abierta por la clase de prueba (FormTest).
    private WebDriver driver;

    // 'wait': Permite sincronizar la prueba esperando que los elementos carguen en el DOM.
    private WebDriverWait wait;

    // =====================================================================================
    // MÓDULO 2: ENCAPSULAMIENTO DE LOCALIZADORES DOM (Atributos Privados By)
    // =====================================================================================
    // ¿POR QUÉ PRIVADOS?: Para que ninguna prueba externa modifique los localizadores directamente.
    // Si la web cambia un ID, solo se actualiza aquí una sola vez.

    // Localizador del campo de texto 'First Name' mediante su atributo HTML id="first-name"
    private By txtNombre = By.id("first-name");

    // Localizador del campo de texto 'Last Name' mediante su atributo HTML id="last-name"
    private By txtApellido = By.id("last-name");

    // Localizador del campo de texto 'Job Title' mediante su atributo HTML id="job-title"
    private By txtCargo = By.id("job-title");

    // Localizador del botón de opción (Radio button) de nivel educativo 'College' (id="radio-button-2")
    private By radioUniversidad = By.id("radio-button-2");

    // Localizador de la casilla de verificación (Checkbox) de género 'Male' (id="checkbox-1")
    private By chkMasculino = By.id("checkbox-1");

    // Localizador del menú desplegable nativo <select> de años de experiencia (id="select-menu")
    private By selectExperiencia = By.id("select-menu");

    // Localizador del campo selector de fecha (id="datepicker")
    private By txtFecha = By.id("datepicker");

    // Localizador del botón principal de envío mediante XPath relativo que busca la clase 'btn-primary'
    private By btnSubmit = By.xpath("//a[contains(@class,'btn-primary')]");

    // Localizador del mensaje de confirmación final mediante XPath que busca el contenedor con clase 'alert'
    private By msgRespuesta = By.xpath("//div[contains(@class,'alert')]");

    // =====================================================================================
    // MÓDULO 3: CONSTRUCTOR DE LA CLASE DE PÁGINA
    // =====================================================================================
    /**
     * Constructor que recibe el WebDriver activo desde la prueba (FormTest.java).
     * @param driver Instancia del navegador Chrome inicializado en FormTest.
     */
    public FormPage(WebDriver driver) {
        // Asignamos el driver recibido a nuestra variable interna para tener control de la ventana
        this.driver = driver;
        // Configuramos una espera explícita inteligente de máximo 10 segundos
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // =====================================================================================
    // MÓDULO 4: MÉTODOS DE ACCIÓN E INTERACCIÓN CON ELEMENTOS DEL FORMULARIO
    // =====================================================================================

    /**
     * Módulo 4.1: Diligenciamiento de Nombre y Apellido.
     * ¿De dónde viene?: Recibe las cadenas enviadas desde FormTest.java (ej. "David", "Gil").
     * ¿Qué hace?: Espera a que el campo esté visible, borra contenido previo y escribe el texto.
     */
    public void ingresarNombreCompleto(String nombre, String apellido) {
        // Espera explícita: Asegura que el input 'txtNombre' esté cargado y visible en el navegador
        WebElement inputNombre = wait.until(ExpectedConditions.visibilityOfElementLocated(txtNombre));
        // Limpia cualquier texto residual en el campo
        inputNombre.clear();
        // Envía la pulsación de teclas con el nombre indicado
        inputNombre.sendKeys(nombre);

        // Localiza el input de apellido
        WebElement inputApellido = driver.findElement(txtApellido);
        // Limpia el input de apellido
        inputApellido.clear();
        // Escribe el apellido indicado
        inputApellido.sendKeys(apellido);
    }

    /**
     * Módulo 4.2: Diligenciamiento del Cargo / Puesto laboral.
     * @param cargo Texto que describe la ocupación (ej. "Analista QA ADSO").
     */
    public void ingresarCargo(String cargo) {
        // Busca el elemento del cargo en el DOM
        WebElement inputCargo = driver.findElement(txtCargo);
        // Limpia el contenido previo del campo
        inputCargo.clear();
        // Simula la escritura del cargo
        inputCargo.sendKeys(cargo);
    }

    /**
     * Módulo 4.3: Selección de Nivel Educativo (Radio Button).
     * ¿Qué hace?: Verifica si el radio button está marcado; si no lo está, le hace clic.
     */
    public void seleccionarNivelEducativo() {
        // Localiza el radio button de educación universitaria
        WebElement radio = driver.findElement(radioUniversidad);
        // Condicional lógico: Solo hace clic si aún no ha sido seleccionado por el usuario
        if (!radio.isSelected()) {
            radio.click();
        }
    }

    /**
     * Módulo 4.4: Selección de Género (Checkbox).
     * ¿Qué hace?: Valida el estado de la casilla y la marca si está desmarcada.
     */
    public void seleccionarGenero() {
        // Localiza la casilla de verificación
        WebElement chk = driver.findElement(chkMasculino);
        // Condicional lógico: Si la casilla no está marcada, emula el clic para activarla
        if (!chk.isSelected()) {
            chk.click();
        }
    }

    /**
     * Módulo 4.5: Selección de Experiencia en Lista Desplegable (<select> nativo).
     * @param textoVisible Opción textual que el usuario ve en pantalla (ej. "2-4").
     */
    public void seleccionarExperiencia(String textoVisible) {
        // Localiza el elemento <select> en el HTML
        WebElement elementoSelect = driver.findElement(selectExperiencia);
        // Instancia la clase especializada Select de Selenium para manipular opciones
        Select combo = new Select(elementoSelect);
        // Selecciona la opción deseada por su texto visible en la interfaz
        combo.selectByVisibleText(textoVisible);
    }

    /**
     * Módulo 4.6: Ingreso de Fecha en el calendario.
     * @param fecha Cadena con formato de fecha (ej. "10/27/2026").
     */
    public void ingresarFecha(String fecha) {
        // Localiza el campo del calendario datepicker
        WebElement campoFecha = driver.findElement(txtFecha);
        // Escribe la fecha directamente en el input
        campoFecha.sendKeys(fecha);
    }

    /**
     * Módulo 4.7: Envío del Formulario (Submit).
     * ¿Qué hace?: Espera a que el botón esté habilitado y hace clic para enviar los datos.
     */
    public void enviarFormulario() {
        // Espera explícita hasta que el botón Submit sea clickeable para evitar errores de clic
        WebElement boton = wait.until(ExpectedConditions.elementToBeClickable(btnSubmit));
        // Ejecuta la acción de clic sobre el botón
        boton.click();
    }

    // =====================================================================================
    // MÓDULO 5: OBTENCIÓN DE RESULTADOS PARA ASERCIÓN
    // =====================================================================================
    /**
     * Módulo 5.1: Captura del mensaje de confirmación del servidor.
     * ¿Para qué sirve?: Retorna el texto del mensaje emergente para que la prueba en 'FormTest.java'
     * pueda validar si el proceso fue exitoso usando assertTrue().
     * @return Texto extraído del contenedor de alerta de la web.
     */
    public String obtenerMensajeConfirmacion() {
        // Espera a que la alerta de respuesta sea visible tras el envío del formulario
        WebElement alerta = wait.until(ExpectedConditions.visibilityOfElementLocated(msgRespuesta));
        // Extrae y devuelve el texto que muestra la interfaz web
        return alerta.getText();
    }
}