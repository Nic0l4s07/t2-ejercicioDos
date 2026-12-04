package steps;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginSteps {
    private final WebDriver driver;

    public LoginSteps(GlobalSteps global) {
        this.driver = global.driver;
    }

    @When("Ingreso el usuario {string} y la contrasena {string}")
    public void ingresoCredenciales(String usuario, String contrasena) {
        driver.findElement(By.id("username")).sendKeys(usuario);
        driver.findElement(By.id("password")).sendKeys(contrasena);
    }

    @When("Hago clic en el boton de login")
    public void clicEnLogin() {
        driver.findElement(By.id("loginBtn")).click();
    }

    @Then("Se muestra el mensaje {string}")
    public void verificoMensaje(String mensajeEsperado) {
        String mensajeReal = driver.findElement(By.id("mensaje")).getText();
        Assertions.assertEquals(mensajeEsperado, mensajeReal);
    }
}
