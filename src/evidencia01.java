import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.io.File;

public class evidencia01 {

    public static void main(String[] args) {

        WebDriver dr = new ChromeDriver();
        WebDriverWait wt = new WebDriverWait(dr, Duration.ofSeconds(30));

        File carpeta = new File("evidencias_1");
        carpeta.mkdirs();

        try {
            dr.manage().window().maximize();

            dr.get("https://www.demoblaze.com/");

            wt.until(ExpectedConditions.visibilityOfElementLocated(By.linkText("Nexus 6")));

            File img1 = new File(carpeta, "01_catalogo.png");
            FileHandler.copy(((TakesScreenshot) dr).getScreenshotAs(OutputType.FILE), img1);

            System.out.println("Paso 1 listo: catálogo");

            wt.until(ExpectedConditions.elementToBeClickable(By.linkText("Phones"))).click();

            wt.until(ExpectedConditions.elementToBeClickable(By.linkText("Nexus 6"))).click();

            String nombre = wt.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h2.name"))).getText();

            System.out.println("Producto en detalle: " + nombre);

            File img2 = new File(carpeta, "02_detalle.png");
            FileHandler.copy(((TakesScreenshot) dr).getScreenshotAs(OutputType.FILE), img2);

            wt.until(ExpectedConditions.elementToBeClickable(By.linkText("Add to cart"))).click();

            Alert alerta = wt.until(ExpectedConditions.alertIsPresent());

            System.out.println("Alerta: " + alerta.getText());
            alerta.accept();

            dr.get("https://www.demoblaze.com/cart.html");

            wt.until(ExpectedConditions.urlContains("cart.html"));

            System.out.println("URL actual: " + dr.getCurrentUrl());
            wt.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[normalize-space()='Products']")));

            WebElement producto = wt.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//td[normalize-space()='" + nombre + "']")));

            System.out.println("Producto en carrito: " + producto.getText());

            File img3 = new File(carpeta, "03_carrito.png");
            FileHandler.copy(((TakesScreenshot) dr).getScreenshotAs(OutputType.FILE), img3);


            System.out.println("Imagen 1: " + img1.getAbsolutePath());
            System.out.println("Imagen 2: " + img2.getAbsolutePath());
            System.out.println("Imagen 3: " + img3.getAbsolutePath());

            System.out.println("PRUEBA EXITOSA");

        } catch (Exception e) {

        } finally {
            dr.quit();
        }
    }
}