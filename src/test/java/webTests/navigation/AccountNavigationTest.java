package webTests.navigation;

import apiService.User;
import apiService.UserForBurgerService;
import io.qameta.allure.Step;
import model.Header;
import model.LoginForm;
import model.PersonalAccountPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import webDriver.Browser;
import webDriver.WebBrowser;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Тесты навигации по страницам")
public class AccountNavigationTest {

    private static final String BASE_PAGE_URL = "https://stellarburgers.nomoreparties.site/";
    private static final String PERSONAL_ACCOUNT_URL = "https://stellarburgers.nomoreparties.site/account/profile";

    private static final String TEST_NAME = "test_username";
    private static final String TEST_EMAIL = "test_email@email.ru";
    private static final String TEST_PASSWORD = "password123";

    private WebDriver driver;
    private WebBrowser browserFactory;

    private UserForBurgerService userForBurgerService;
    private User user;
    private String authToken;

    private Header header;
    private LoginForm loginForm;
    private PersonalAccountPage personalAccountPage;

    @BeforeEach
    @DisplayName("Подготовка тестовых данных")
    @Step("Создать тестового пользователя")
    public void before() {
        browserFactory = new WebBrowser();
        driver = browserFactory.getWebDriver(Browser.CHROME);
        header = new Header(driver);
        loginForm = new LoginForm(driver);
        personalAccountPage = new PersonalAccountPage(driver);

        userForBurgerService = new UserForBurgerService();
        user = new User(TEST_NAME, TEST_EMAIL, TEST_PASSWORD);
        authToken = userForBurgerService.createUser(user).extract().jsonPath().getString("accessToken");
    }

    @AfterEach
    @DisplayName("Очистка тестовых данных")
    @Step("Удалить тестового пользователя")
    public void after() {
        if (driver != null) {
            driver.quit();
        }
        if (authToken != null) {
            userForBurgerService.deleteUser(authToken);
        }
    }

    @Test
    @DisplayName("Переход в личный кабинет")
    public void goToPersonalAccountFromMainPage() {
        loginForm.openLoginPage();
        loginForm.fillAndSubmitLoginForm();
        loginForm.verifySuccessfulLogin();
        header.clickPersonalAccountButton();
        personalAccountPage.waitForPersonalAccountPage();
        assertEquals(PERSONAL_ACCOUNT_URL, driver.getCurrentUrl(), "Не удалось перейти в личный кабинет");
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор")
    void goToConstructorFromPersonalAccount() {
        loginForm.openLoginPage();
        loginForm.fillAndSubmitLoginForm();
        loginForm.verifySuccessfulLogin();
        header.clickPersonalAccountButton();
        personalAccountPage.waitForPersonalAccountPage();
        header.clickConstructorButton();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.urlToBe(BASE_PAGE_URL));
        assertEquals(BASE_PAGE_URL, driver.getCurrentUrl(), "Не удалось перейти в конструктор");

    }

    @Test
    @DisplayName("Переход из личного кабинета на главную страницу нажатием на логотип")
    void goToMainPageFromPersonalAccountByClickLogo() {
        loginForm.openLoginPage();
        loginForm.fillAndSubmitLoginForm();
        loginForm.verifySuccessfulLogin();
        header.clickPersonalAccountButton();
        personalAccountPage.waitForPersonalAccountPage();
        header.clickLogoStellarBurgers();
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.urlToBe(BASE_PAGE_URL));
        assertEquals(BASE_PAGE_URL, driver.getCurrentUrl(), "Не удалось перейти на главную страницу");
    }
}
