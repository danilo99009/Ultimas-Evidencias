import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.io.File;


public class evidencia03 {
        public static void main(String[] args) {
            WebDriver dr = new ChromeDriver();
            WebDriverWait wt = new WebDriverWait(dr, Duration.ofSeconds(10));

            try {
                dr.get("https://www.demoblaze.com/");
                dr.manage().window().maximize();

                File carpeta = new File("evidencias_fecha");
                carpeta.mkdirs();

                String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
                System.out.println("Fecha y hora de la ejecución: " + fecha);

                wt.until(ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")));
                File inicio = new File(carpeta, "inicio_" + fecha + ".png");
                FileHandler.copy(((TakesScreenshot) dr).getScreenshotAs(OutputType.FILE), inicio);

                wt.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".card-title a"))).click();
                wt.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h2.name")));

                File detalle = new File(carpeta, "detalle_" + fecha + ".png");
                FileHandler.copy(((TakesScreenshot) dr).getScreenshotAs(OutputType.FILE), detalle);

                System.out.println("Archivo 1: " + inicio.getName());
                System.out.println("Archivo 2: " + detalle.getName());
                System.out.println("Ruta: " + carpeta.getAbsolutePath());

            } catch (Exception e) {
                System.out.println("Error: " + e);
            } finally {
                dr.quit();
            }
        }


}
