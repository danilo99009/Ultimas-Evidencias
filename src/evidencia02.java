import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import java.io.File;

public class evidencia02 {


        public static void main(String[] args) {
            WebDriver dr = new ChromeDriver();
            WebDriverWait wt = new WebDriverWait(dr, Duration.ofSeconds(15));

            try {
                dr.get("https://automationexercise.com/products");
                dr.manage().window().maximize();

                WebElement tarjeta = wt.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".features_items .product-image-wrapper")));
                ((JavascriptExecutor) dr).executeScript("arguments[0].scrollIntoView({block:'center'});", tarjeta);

                File carpeta = new File("capturas_evidencia02");
                carpeta.mkdirs();

                File archivo1 = new File(carpeta, "tarjeta_producto.png");
                FileHandler.copy(tarjeta.getScreenshotAs(OutputType.FILE), archivo1);

                WebElement buscador = wt.until(ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
                ((JavascriptExecutor) dr).executeScript("arguments[0].scrollIntoView({block:'center'});", buscador);
                File archivo2 = new File(carpeta, "campo_busqueda.png");
                FileHandler.copy(buscador.getScreenshotAs(OutputType.FILE), archivo2);


                if (archivo1.exists() && archivo2.exists()) {
                    System.out.println("Prueba exitosa: ambas capturas fueron creadas");
                } else {
                    System.out.println("Prueba fallida: falta alguna captura");
                }

            } catch (Exception e) {
                System.out.println("Error: " + e);
            } finally {
                dr.quit();
            }
        }









}
