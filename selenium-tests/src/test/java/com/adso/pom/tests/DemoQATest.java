package com.adso.pom.tests;

// =========================================================================================
// IMPORTACIONES: LIBRERÍAS DE SELENIUM, WEBDRIVERMANAGER, JUNIT 5 Y CLASES PROPIAS
// =========================================================================================
// Importa la clase de página 'DemoQAPage' (Page Object) donde están encapsulados los localizadores y métodos web:
import com.adso.pom.pages.DemoQAPage;

// Importa WebDriverManager de BoniGarcia para descargar y configurar automáticamente el ChromeDriver:
import io.github.bonigarcia.wdm.WebDriverManager;

// Importa la anotación @AfterEach de JUnit 5 que se ejecuta obligatoriamente al finalizar cada prueba:
import org.junit.jupiter.api.AfterEach;

// Importa la anotación @BeforeEach de JUnit 5 que se ejecuta antes de iniciar cada prueba:
import org.junit.jupiter.api.BeforeEach;

// Importa la anotación @DisplayName para asignarle un título legible y formal a la prueba en los reportes:
import org.junit.jupiter.api.DisplayName;

// Importa la anotación @Test que indica que el método es un caso de prueba ejecutable por JUnit 5:
import org.junit.jupiter.api.Test;

// Importa la interfaz WebDriver de Selenium para interactuar y controlar el navegador web:
import org.openqa.selenium.WebDriver;

// Importa la clase ChromeDriver de Selenium que implementa el control sobre Google Chrome:
import org.openqa.selenium.chrome.ChromeDriver;

// Importa ChromeOptions para agregar parámetros de configuración y banderas de inicio a Chrome:
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;

// Importa el método estático assertEquals de JUnit 5 para validar que dos valores sean exactamente iguales:
import static org.junit.jupiter.api.Assertions.assertEquals;

// Importa el método estático assertTrue de JUnit 5 para verificar que una condición lógica sea verdadera:
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * =========================================================================================
 * CLASE DE PRUEBA (TEST SUITE): DemoQATest
 * =========================================================================================
 * ¿QUÉ ES Y PARA QUÉ SIRVE?:
 * Representa la suite de pruebas automatizadas sobre la página de formularios
 * de DemoQA.
 * Aplica el patrón de diseño Page Object Model (POM):
 * - Esta clase actúa como ORQUESTADOR: No busca IDs en el HTML ni hace clics
 * manuales.
 * - Toda la interacción con la interfaz gráfica se delega al objeto
 * 'demoQAPage'.
 * - Controla de forma inteligente los dos flujos del reto:
 * * FLUJO 1 (Éxito): Si todos los datos están completos, valida el modal de
 * éxito.
 * * FLUJO 2 (Fallo Controlado): Si falta algún campo obligatorio, valida el
 * bloqueo del envío.
 * =========================================================================================
 */
public class DemoQATest {

    // =====================================================================================
    // MÓDULO 1: VARIABLES GLOBALES Y PANEL DE DATOS CONFIGURABLES
    // =====================================================================================

    // 'driver': Almacena la instancia activa del navegador Google Chrome durante la
    // prueba:
    private WebDriver driver;

    // 'demoQAPage': Instancia del Page Object para invocar las acciones sobre la
    // página de DemoQA:
    private DemoQAPage demoQAPage;

    // -------------------------------------------------------------------------------------
    // PANEL DE DATOS CONFIGURABLES:
    // Puedes modificar estos valores libremente o dejarlos vacíos ("") para probar
    // el sistema:
    // -------------------------------------------------------------------------------------

    // Variable para el primer nombre (campo obligatorio en DemoQA):
    public static String nombre = "";

    // Variable para el apellido (campo obligatorio en DemoQA):
    public static String apellido = "Gil Cifuentes";

    // Variable para el correo electrónico del estudiante:
    public static String email = "gilsantiago@adso.edu.co";

    // Variable para el género (obligatorio: "Male", "Female", "Other" o "" para
    // dejarlo sin marcar):
    public static String genero = "Male";

    // Variable para el teléfono móvil (obligatorio: debe tener 10 dígitos numéricos
    // exactos):
    public static String telefono = "3133568187";

    // Variable para la dirección de residencia actual:
    public static String direccion = "Calle 13 # 2 - 42, Funza Cundinamarca";

    // Variable para la materia o asignatura de estudio:
    public static String materia = "Physics";

    // Variable para el día de nacimiento en el calendario:
    public static String dia = "21";

    // Variable para el mes de nacimiento en inglés (coincide con el selector de
    // DemoQA):
    public static String mes = "August";

    // Variable para el año de nacimiento en el selector:
    public static String anio = "2007";

    // Variable para el estado de residencia (menú desplegable dependiente):
    public static String estado = "NCR";

    // Variable para la ciudad de residencia (menú desplegable filtrado por el
    // estado):
    public static String ciudad = "Delhi";

    // =====================================================================================
    // MÓDULO 2: CONFIGURACIÓN PREVIA AL CASO DE PRUEBA (@BeforeEach)
    // =====================================================================================
    /**
     * Este método se ejecuta automáticamente antes de iniciar el caso de
     * prueba @Test.
     * Sirve para inicializar el navegador, maximizarlo y abrir la página web
     * limpia.
     */
    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();

        File chromiumLinux = new File("/usr/bin/chromium");
        if (chromiumLinux.exists()) {
            options.setBinary("/usr/bin/chromium");
            System.setProperty("webdriver.chrome.driver", "/usr/bin/chromedriver");
        } else {
            WebDriverManager.chromedriver().setup();
        }

        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);
        driver.get("https://demoqa.com/automation-practice-form");
        demoQAPage = new DemoQAPage(driver);
    }

    // =====================================================================================
    // MÓDULO 3: EJECUCIÓN DEL CASO DE PRUEBA CON PATRÓN POM (@Test)
    // =====================================================================================
    /**
     * Caso de prueba automatizado principal.
     * Evalúa de forma autónoma:
     * - Si el modal se abre -> Todo fue correcto (Flujo 1).
     * - Si el modal no se abre -> Faltaron campos y valida el fallo controlado
     * (Flujo 2).
     * 
     * @throws InterruptedException Permite pausas visuales con Thread.sleep().
     */
    @Test
    @DisplayName("CP01 - Automatización de Formulario DemoQA (Flujo 1 / Flujo 2)")
    public void testFormularioDemoQA() throws InterruptedException {
        // Imprime un encabezado inicial en la consola de comandos:
        System.out.println("Ejecutando prueba con Patrón POM en DemoQA...");

        // ---------------------------------------------------------------------------------
        // PASO 1: Diligenciamiento de campos delegando la acción en el Page Object
        // ---------------------------------------------------------------------------------
        // Envía nombre, apellido, correo, teléfono y dirección a los campos de texto:
        demoQAPage.ingresarDatos(nombre, apellido, email, telefono, direccion);

        // Si se definió un género en el Módulo 1, hace clic en el radio button
        // correspondiente:
        if (genero != null && !genero.trim().isEmpty()) {
            demoQAPage.seleccionarGenero(genero);
        }

        // Selecciona la fecha de nacimiento en el widget de calendario (datepicker):
        demoQAPage.seleccionarFechaNacimiento(dia, mes, anio);

        // Si se definió una asignatura, la escribe y la confirma con la tecla ENTER:
        if (materia != null && !materia.trim().isEmpty()) {
            demoQAPage.seleccionarSubject(materia);
        }

        // Marca los pasatiempos (Sports: true, Reading: true, Music: false):
        demoQAPage.seleccionarHobbies(true, true, false);

        // Sube de forma desatendida el archivo de evidencia local al input tipo file:
        demoQAPage.subirArchivo();

        // Si se definieron estado y ciudad, los selecciona en los menús dependientes de
        // React:
        if (estado != null && !estado.trim().isEmpty() && ciudad != null && !ciudad.trim().isEmpty()) {
            demoQAPage.seleccionarEstadoYCiudad(estado, ciudad);
        }

        // ---------------------------------------------------------------------------------
        // PASO 2: Envío formal del formulario pulsando el botón Submit
        // ---------------------------------------------------------------------------------
        // Hace scroll hacia el botón 'Submit' y le da clic mediante JavaScript:
        demoQAPage.enviarFormulario();

        // ---------------------------------------------------------------------------------
        // PASO 3: Verificación automática del resultado obtenido tras el envío
        // ---------------------------------------------------------------------------------
        // Comprueba si la ventana modal de confirmación de éxito está visible en
        // pantalla:
        boolean modalAbierto = demoQAPage.isModalPresent();

        // Estructura condicional que bifurca la prueba entre Éxito (Flujo 1) o Fallo
        // (Flujo 2):
        if (modalAbierto) {
            // =============================================================================
            // RAMA DEL FLUJO 1: TODOS LOS CAMPOS OBLIGATORIOS ESTUVIERON CORRECTOS
            // =============================================================================
            // Imprime en consola el separador del Flujo 1:
            System.out.println("\n==========================================================");
            System.out.println(" FLUJO 1 (ÉXITO): Todos los datos están correctos ");
            System.out.println("==========================================================");

            // Extrae el texto del encabezado del modal emergente devuelto por DemoQA:
            String mensajeModal = demoQAPage.obtenerTituloModal();

            // Imprime en consola el texto exacto devuelto por la interfaz:
            System.out.println("Mensaje devuelto por la web: \"" + mensajeModal + "\"");

            // ASERCIÓN JUNIT 5: Comprueba que el texto contenga la confirmación esperada:
            assertTrue(mensajeModal.contains("Thanks for submitting the form"),
                    "LA PRUEBA FALLÓ: El mensaje del modal no fue el esperado.");

            // Notifica en la consola que la aserción de éxito se cumplió
            // satisfactoriamente:
            System.out.println("PRUEBA PASÓ: Registro completado exitosamente.");

        } else {
            // =============================================================================
            // RAMA DEL FLUJO 2: SE DEJARON CAMPOS OBLIGATORIOS VACÍOS O INVÁLIDOS
            // =============================================================================
            // Imprime en consola el separador del Flujo 2:
            System.out.println("\n==========================================================");
            System.out.println(" FLUJO 2 (FALLO CONTROLADO): Validación de campos requeridos ");
            System.out.println("==========================================================");

            // Llama al método de la página que lista limpiamente qué campos obligatorios
            // faltan:
            demoQAPage.imprimirDiagnosticoCamposVacios();

            // Obtiene la clase CSS actual de la etiqueta <form> en el HTML:
            String claseValidacion = demoQAPage.obtenerClaseValidacionFormulario();

            // ASERCIÓN JUNIT 5: Valida que el formulario haya adoptado la clase
            // 'was-validated':
            assertEquals("was-validated", claseValidacion,
                    "LA PRUEBA FALLÓ: El formulario no activó la validación 'was-validated'.");

            // ASERCIÓN JUNIT 5: Valida estrictamente que el modal NO se haya desplegado
            // (false):
            assertEquals(false, modalAbierto,
                    "LA PRUEBA FALLÓ: El modal de éxito no debe abrirse si hay campos vacíos.");

            // Notifica en la consola que la validación controlada de error se cumplió con
            // éxito:
            System.out.println("PRUEBA PASÓ: Validación predeterminada activada correctamente.");
        }

        // Pausa táctica de 2 segundos para permitir la observación visual antes de
        // cerrar:
        Thread.sleep(2000);
    }

    // =====================================================================================
    // MÓDULO 4: LIMPIEZA Y CIERRE DE RECURSOS (@AfterEach)
    // =====================================================================================
    /**
     * Este método se ejecuta automáticamente al finalizar la prueba (haya pasado o
     * fallado).
     * Libera la memoria RAM cerrando el navegador y terminando los procesos en
     * segundo plano.
     */
    @AfterEach
    public void tearDown() {
        // Valida que el navegador haya sido inicializado previamente para evitar
        // NullPointerException:
        if (driver != null) {
            // Imprime un aviso en la consola informando el cierre de la sesión:
            System.out.println("Cerrando sesión de Chrome...");

            // Cierra todas las ventanas de Chrome abiertas y termina el proceso
            // ChromeDriver.exe:
            driver.quit();
        }
    }
}
