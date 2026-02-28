import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver; // O FirefoxDriver

public class SauceDemoSimple {
    public static void main(String[] args) {
        // En versiones recientes de Selenium 4, ya no necesitas System.setProperty
        WebDriver driver = new ChromeDriver();

        try {
            // Navegar a SauceDemo
            driver.get("https://www.saucedemo.com");

            // Verificar título
            if (driver.getTitle().contains("Swag Labs")) {
                System.out.println("Título verificado correctamente");
            }

            // Localizar elementos e interactuar
            WebElement userField = driver.findElement(By.id("user-name"));
            userField.clear();
            userField.sendKeys("standard_user");

            WebElement passField = driver.findElement(By.id("password"));
            passField.sendKeys("secret_sauce");
            passField.sendKeys(Keys.RETURN);

            // Verificar que entramos (buscando el título de la sección de productos)
            WebElement productTitle = driver.findElement(By.className("title"));
            if (productTitle.getText().equals("Products")) {
                System.out.println("Login exitoso.");
            }

        } finally {
            // Siempre cerrar el driver
            driver.quit();
        }
    }
}