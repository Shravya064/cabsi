
package uvce.cabsi;
import org.openqa.selenium.chrome.ChromeOptions;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumTest {

    @Test
    public void testGoogleTitle() {

    	ChromeOptions options = new ChromeOptions();
    	options.addArguments("--headless=new");
    	options.addArguments("--no-sandbox");
    	options.addArguments("--disable-dev-shm-usage");
    	String chromeBinary = System.getenv("CHROME_BINARY");

    	if (chromeBinary != null && !chromeBinary.isBlank()) {
    	    options.setBinary(chromeBinary);
    	}
    	WebDriver driver = new ChromeDriver(options);

        try {
            driver.get("https://www.google.com");

            String title = driver.getTitle();

            System.out.println("Page Title: " + title);

            assertTrue(title.contains("Google"));

        } finally {
            driver.quit();
        }
    }
}
