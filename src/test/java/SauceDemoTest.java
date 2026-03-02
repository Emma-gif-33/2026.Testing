import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import java.util.List;

public class SauceDemoTest {
    private WebDriver driver;

    @BeforeEach
    public void setUp() {
        // En Java, es buena práctica añadir esperas implícitas
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.manage().window().maximize();
    }

    @Test
    public void testLoginYCarrito() {
        // 1. Navegar
        driver.get("https://www.saucedemo.com");

        // 2. Verificar título (assert "Python" in driver.title)
        assertTrue(driver.getTitle().contains("Swag Labs"), "El título no coincide");

        // 3. Login (interacción con elementos)
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();

        // 4. Verificar que entramos (Visualización de productos)
        WebElement tituloPagina = driver.findElement(By.className("title"));
        assertEquals("Products", tituloPagina.getText());

        // 5. Ejemplo de interacción: Agregar al carrito
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

        // Verificar que el carrito ahora tiene un "1"
        WebElement badgeCarrito = driver.findElement(By.className("shopping_cart_badge"));
        assertEquals("1", badgeCarrito.getText());
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
           // driver.quit();
        }
    }
}