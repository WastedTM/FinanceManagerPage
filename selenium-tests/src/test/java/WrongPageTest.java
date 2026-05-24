import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class WrongPageTest {

    @Test
    public void wrongPageTest() {
        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://wastedtm.github.io/page/wrong-page");

            assertTrue(
                    driver.getPageSource().contains("FinanceManager"),
                    "Очікуваний текст FinanceManager не знайдено"
            );
        } finally {
            driver.quit();
        }
    }
}