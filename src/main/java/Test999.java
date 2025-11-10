import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Test999 {
    public static void main(String[] args) {
        FirefoxDriver driver=new FirefoxDriver();

        driver.get("https://www.google.com");
        driver.manage().window().maximize();

        WebElement searchBox = driver.findElement(By.name("q"));
        searchBox.sendKeys("computer");
        searchBox.submit();

        driver.quit();
    }
}
