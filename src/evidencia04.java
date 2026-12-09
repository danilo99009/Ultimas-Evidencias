import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.File;
import java.io.FileWriter;
import java.time.Duration;
import java.time.LocalDateTime;

public class evidencia04 {

    public static void main(String[] args) throws Exception {

        WebDriver dr = new ChromeDriver();
        WebDriverWait wt = new WebDriverWait(dr, Duration.ofSeconds(15));
      File carpeta = new File("registros");
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }

        File archivo = new File("registros/prueba_busqueda.log");
        FileWriter log = new FileWriter(archivo, true);

        try {
            log.write("Inicio de la prueba: " + LocalDateTime.now() + "\n");

            dr.get("https://automationexercise.com/products");
            dr.manage().window().maximize();
            wt.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
            log.write("Página de productos abierta - " + LocalDateTime.now() + "\n");

            WebElement campo = dr.findElement(By.id("search_product"));
            campo.sendKeys("jean");
            log.write("Término buscado: jean - " + LocalDateTime.now() + "\n");

            WebElement buscar = wt.until(ExpectedConditions.elementToBeClickable(By.id("submit_search")));
            ((JavascriptExecutor) dr).executeScript("arguments[0].scrollIntoView({block:'center'});", buscar);

            try {
                buscar.click();
            } catch (Exception e) {

                ((JavascriptExecutor) dr).executeScript("arguments[0].click();", buscar);
            }
            log.write("Clic en Search - " + LocalDateTime.now() + "\n");

            String encabezado = wt.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".features_items h2.title"))).getText();
            log.write("Encabezado encontrado: " + encabezado + " - " + LocalDateTime.now() + "\n");

            if (encabezado.toLowerCase().contains("searched products")) {
                log.write("Validación exitosa: resultados encontrados - " + LocalDateTime.now() + "\n");
                System.out.println("La prueba pasó");
            } else {
                log.write("Validación fallida - " + LocalDateTime.now() + "\n");
                System.out.println("No pasó la prueba");
            }


        } finally {
            log.write("Fin de la prueba: " + LocalDateTime.now() + "\n");
            log.close();
            dr.quit();
            System.out.println("Archivo LOG: " + archivo.getAbsolutePath());
        }
    }
}