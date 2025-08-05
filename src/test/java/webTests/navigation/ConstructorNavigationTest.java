package webTests.navigation;

import io.qameta.allure.Step;
import model.HomePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import webDriver.Browser;
import webDriver.WebBrowser;

@DisplayName("Тесты навигации по разделам конструктора")
public class ConstructorNavigationTest {

    private static final String BASE_PAGE_URL = "https://stellarburgers.nomoreparties.site/";

    private static final String BUNS = "Булки";
    private static final String SAUCES = "Соусы";
    private static final String FILLINGS = "Начинки";

    private WebDriver driver;
    private WebBrowser browserFactory;
    private HomePage homePage;

    @BeforeEach
    @DisplayName("Инициализация браузера и страницы")
    @Step("Открыть главную страницу")
    public void before() {
        browserFactory = new WebBrowser();
        driver = browserFactory.getWebDriver(Browser.CHROME);
        homePage = new HomePage(driver);
        driver.get(BASE_PAGE_URL);
    }

    @AfterEach
    @DisplayName("Завершение теста")
    public void after() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Переход к разделу 'Булки' в конструкторе")
    public void switchToBunsSection() {
        // Переключаемся на другой таб
        homePage.clickSauceTab();
        homePage.waitingChangingTab(SAUCES);
        // Возвращаемся к табу Булки
        homePage.clickBunsTab();
        homePage.waitingChangingTab(BUNS);

        homePage.verifySelectedTab(BUNS);
        homePage.verifyVisibilityOfBunsTab();
    }

    @Test
    @DisplayName("Переход к разделу 'Соусы' в конструкторе")
    public void switchToSaucesSection() {
        homePage.clickSauceTab();
        homePage.waitingChangingTab(SAUCES);

        homePage.verifySelectedTab(SAUCES);
        homePage.verifyVisibilityOfSaucesTab();
    }

    @Test
    @DisplayName("Переход к разделу 'Начинки' в конструкторе")
    public void switchToFillingsSection() {
        homePage.clickFillingsTab();
        homePage.waitingChangingTab(FILLINGS);

        homePage.verifySelectedTab(FILLINGS);
        homePage.verifyVisibilityOfFillingsTab();
    }
}
