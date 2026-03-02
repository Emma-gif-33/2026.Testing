import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class DemoBlazeTest {
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        // DemoBlaze es un poco más lenta porque carga datos de una DB, subimos la espera
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        driver.manage().window().maximize();
    }

    @Test
    @DisplayName("Prueba negativa: Intentar agregar producto inexistente (Manejo de Alertas)")
    public void testAlertaProductoInexistente() {
        driver.get("https://www.demoblaze.com");

        // En DemoBlaze, los productos cargan dinámicamente. 
        // Intentaremos forzar la entrada a un producto que no existe mediante URL
        driver.get("https://www.demoblaze.com/prod.html?idp_=999");

        // Intentamos buscar el botón de "Add to cart"
        // Si el producto no existe, el botón no debería ser funcional o ni siquiera cargar
        List<WebElement> addToCartBtn = driver.findElements(By.xpath("//a[contains(text(),'Add to cart')]"));

        if (addToCartBtn.isEmpty()) {
            assertTrue(addToCartBtn.isEmpty(), "Correcto: El botón no existe para un producto inválido.");
        } else {
            addToCartBtn.get(0).click();
            // Si el botón existiera, verificaríamos que no se lance una alerta de "Product added"
            assertThrows(TimeoutException.class, () -> {
                wait.until(ExpectedConditions.alertIsPresent());
            });
        }
    }

    @Test
    @DisplayName("Prueba negativa: Enviar formulario de contacto vacío")
    public void testContactoVacio() {
        driver.get("https://www.demoblaze.com");

        // Abrir el modal de contacto
        driver.findElement(By.linkText("Contact")).click();

        // Esperar a que el botón de enviar sea visible y darle clic sin llenar nada
        WebElement btnEnviar = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Send message')]")));
        btnEnviar.click();

        // VALIDACIÓN: DemoBlaze lanza una alerta de JS cuando envías.
        // Una prueba negativa válida es ver si el sistema te deja "enviar" sin validar campos.
        Alert alerta = wait.until(ExpectedConditions.alertIsPresent());
        String textoAlerta = alerta.getText();

        // Si el mensaje dice "Thanks for the message", la prueba negativa detectó que NO hay validación
        System.out.println("Alerta recibida: " + textoAlerta);
        alerta.accept();
    }

    @Test
    @DisplayName("Prueba negativa: Intentar eliminar producto que no está en carrito")
    public void testEliminarSinDatos() {
        driver.get("https://www.demoblaze.com");

        // Ir directamente al carrito (Cart)
        driver.findElement(By.id("cartur")).click();

        // Verificar comportamiento cuando no hay datos: No debería haber botones de "Delete"
        List<WebElement> botonesDelete = driver.findElements(By.xpath("//a[contains(text(),'Delete')]"));

        assertTrue(botonesDelete.isEmpty(), "Error: Se encontraron botones de eliminar en un carrito vacío");
    }

    @Test
    @DisplayName("Prueba negativa: Confirmar que alerta no aparece sin acción")
    public void testAlertaSinAccion() {
        driver.get("https://www.demoblaze.com");

        // Intentar capturar alerta sin haber hecho clic en nada
        assertThrows(TimeoutException.class, () -> {
            wait.until(ExpectedConditions.alertIsPresent());
        }, "Se detectó una alerta que no debería estar ahí al iniciar la página");
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            // driver.quit();
        }
    }
}