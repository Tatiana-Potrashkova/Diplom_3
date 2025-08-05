package webTests.auth;

import apiService.User;
import apiService.UserForBurgerService;
import io.qameta.allure.Step;
import model.Header;
import model.HomePage;
import model.LoginForm;
import model.PersonalAccountPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import webDriver.Browser;
import webDriver.WebBrowser;

@DisplayName("Тесты на выход пользователя из профиля")
public class LogoutUserTest {

    private static final String TEST_NAME = "test_username";
    private static final String TEST_EMAIL = "test_email@email.ru";
    private static final String TEST_PASSWORD = "password123";

    private WebDriver driver;
    private WebBrowser browserFactory;

    private UserForBurgerService userForBurgerService;
    private User user;
    private String authToken;

    private HomePage homePage;
    private Header header;
    private LoginForm loginForm;
    private PersonalAccountPage personalAccountPage;

    @BeforeEach
    @DisplayName("Подготовка тестовых данных")
    @Step("Создать тестового пользователя")
    public void before() {
        browserFactory = new WebBrowser();
        driver = browserFactory.getWebDriver(Browser.CHROME);
        homePage = new HomePage(driver);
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
    @DisplayName("Выход по кнопке 'Выйти' в личном кабинете")
    public void logoutUserWithPersonalAccountButton() {
        homePage.openMainPage();
        header.clickPersonalAccountButton();
        loginForm.fillAndSubmitLoginForm();
        loginForm.verifySuccessfulLogin();
        header.clickPersonalAccountButton();
        personalAccountPage.waitForPersonalAccountPage();
        personalAccountPage.clickExitLink();
        personalAccountPage.verifySuccessfulLogout();
    }
}
