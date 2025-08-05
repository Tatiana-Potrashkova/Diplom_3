package webTests.auth;

import apiService.Credentials;
import apiService.User;
import apiService.UserForBurgerService;
import io.qameta.allure.Step;
import model.RegisterForm;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import webDriver.Browser;
import webDriver.WebBrowser;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DisplayName("Тесты на регистрацию пользователя")
public class RegisterUserTest {

    private static final String REGISTER_PAGE_URL = "https://stellarburgers.nomoreparties.site/register";
    private static final String LOGIN_PAGE_URL = "https://stellarburgers.nomoreparties.site/login";

    private static final String TEST_NAME = "test_username";
    private static final String TEST_EMAIL = "test_email@email.ru";
    private static final String TEST_PASSWORD = "password123";

    private static final String ERROR_TEXT_PASSWORD_FIELD ="Некорректный пароль";

    private WebDriver driver;
    private WebBrowser browserFactory;
    private RegisterForm registerForm;

    private UserForBurgerService userForBurgerService;
    private User user;

    @BeforeEach
    @DisplayName("Подготовка тестовых данных")
    @Step("Открыть страницу регистрации")
    public void before() {
        browserFactory = new WebBrowser();
        driver = browserFactory.getWebDriver(Browser.CHROME);
        driver.get(REGISTER_PAGE_URL);
        registerForm = new RegisterForm(driver);
        userForBurgerService = new UserForBurgerService();
    }

    @AfterEach
    @DisplayName("Очистка тестовых данных")
    @Step("Удалить тестового пользователя")
    public void after() {
        if (driver != null) {
            driver.quit();
        }
        if (user != null) {
            String authToken = userForBurgerService
                    .loginUser(Credentials.fromUser(user))
                    .extract()
                    .jsonPath()
                    .getString("accessToken");
            userForBurgerService.deleteUser(authToken);
        }
    }

    @Test
    @DisplayName("Успешная регистрация пользователя")
    public void registerUserSuccess() {
        registerForm.waitForRegisterFormHeader();
        registerForm.setName(TEST_NAME);
        registerForm.setEmail(TEST_EMAIL);
        registerForm.setPassword(TEST_PASSWORD);
        registerForm.clickRegisterButton();
        user = new User(TEST_NAME, TEST_EMAIL, TEST_PASSWORD);
        new WebDriverWait(driver, Duration.ofSeconds(3)).until(ExpectedConditions.urlToBe(LOGIN_PAGE_URL));

        assertEquals(LOGIN_PAGE_URL, driver.getCurrentUrl(), "Не удалось перейти на страницу входа");
    }

    @ParameterizedTest
    @DisplayName("Негативные проверки валидации пароля")
    @CsvSource({
            "'12345'",
            "'qwert'",
            "'!@#$%'",
            "''",
            "'     '"
    })
    public void registerUserWithInvalidPassword(String password) {
        registerForm.waitForRegisterFormHeader();
        registerForm.setName(TEST_NAME);
        registerForm.setEmail(TEST_EMAIL);
        registerForm.setPassword(password);
        registerForm.clickRegisterButton();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));
        String actualErrorText = registerForm.getErrorTextPasswordField();

        assertEquals(ERROR_TEXT_PASSWORD_FIELD, actualErrorText, "Текст ошибки не совпадает с ожидаемым");
    }
}
