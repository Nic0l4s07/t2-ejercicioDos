package steps;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.nio.file.Paths;
import java.time.Duration;

public class GlobalSteps {
    WebDriver driver;

    @Before
    public void setup() {
        // 1-2. Configurar e inicializar el WebDriver de Chrome
        driver = new ChromeDriver();
        // 3. Maximizar la ventana
        driver.manage().window().maximize();
        // 4. Eliminar cookies
        driver.manage().deleteAllCookies();
        // 5. Implicit Wait de 10 segundos
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        // 6. Navegar a la pagina del ejercicio (login_acmebank.html)
        String url = Paths.get("src/test/resources/login_acmebank.html")
                .toAbsolutePath().toUri().toString();
        driver.get(url);
    }

    @After
    public void teardown() {
        // Pausa breve para visualizar el resultado antes de cerrar
        try {
            Thread.sleep(3000);
        } catch (InterruptedException interruptedException) {
            Thread.currentThread().interrupt();
        }
        // C. Cerrar la sesion
        driver.quit();
    }
}
