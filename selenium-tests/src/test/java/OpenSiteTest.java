import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class OpenSiteTest {

    @Test
    public void openSiteTest() {
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://wastedtm.github.io/FinanceManagerPage/");

            assertTrue(
                    driver.getCurrentUrl().contains("wastedtm.github.io"),
                    "Сайт не відкрився"
            );
        } finally {
            driver.quit();
        }
    }
}