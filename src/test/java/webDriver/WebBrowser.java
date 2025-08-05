package webDriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.nio.file.Paths;

public class WebBrowser {

    String driversDir = Paths.get(System.getProperty("user.dir"), "src", "main", "resources", "drivers").toString();

    public WebDriver getWebDriver(Browser browser) {
        switch (browser) {
            case CHROME:
                System.setProperty("webdriver.chrome.driver", Paths.get(driversDir, "chromedriver").toString());
                return new ChromeDriver();

            case YANDEX:
                System.setProperty("webdriver.chrome.driver",  Paths.get(driversDir, "yandexdriver").toString());
                return new ChromeDriver();

            default:
                throw new IllegalArgumentException("Неподдерживаемый браузер: " + browser);
        }
    }
}
