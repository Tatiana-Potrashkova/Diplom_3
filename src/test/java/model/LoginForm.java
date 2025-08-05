package model;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.openqa.selenium.support.locators.RelativeLocator.with;

public class LoginForm {

    private static final String BASE_PAGE_URL = "https://stellarburgers.nomoreparties.site/";
    private static final String LOGIN_PAGE_URL = "https://stellarburgers.nomoreparties.site/login";

    private static final String TEST_EMAIL = "test_email@email.ru";
    private static final String TEST_PASSWORD = "password123";

    // Заголовок формы Входа
    private By loginFormHeader = By.xpath(".//h2[text()='Вход']");
    // Поле ввода Email
    private By emailField = with(By.xpath(".//input[@class='text input__textfield text_type_main-default']")).near(By.xpath(".//label[text()='Email']"));
    // Поле ввода Пароль
    private By passwordField = with(By.xpath(".//input[@class='text input__textfield text_type_main-default']")).near(By.xpath(".//label[text()='Пароль']"));
    // Кнопка Войти
    private By loginButton = By.xpath(".//button[text()='Войти']");
    // Ссылка Зарегистрироваться
    private By registerLink = By.xpath(".//a[@class='Auth_link__1fOlj' and text()='Зарегистрироваться']");
    // Ссылка Восстановить пароль
    private By recoverPasswordLink = By.xpath(".//a[@class='Auth_link__1fOlj' and text()='Восстановить пароль']");

    private WebDriver driver;

    public LoginForm(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Открыть страницу логина пользователя")
    public void openLoginPage() {
        driver.get(LOGIN_PAGE_URL);
    }

    @Step("Ожидание загрузки формы Входа")
    public void waitForLoginFormHeader() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(loginFormHeader));
    }

    @Step("Ввести email в форме Входа")
    public void setEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    @Step("Ввести пароль в форме Входа")
    public void setPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    @Step("Нажать на кнопку Войти")
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    @Step("Нажать на ссылку Зарегистрироваться")
    public void clickRegisterLink() {
        driver.findElement(registerLink).click();
    }

    @Step("Нажать на ссылку Восстановить пароль")
    public void clickRecoverPasswordLink() {
        driver.findElement(recoverPasswordLink).click();
    }

    @Step("Заполнить и отправить форму логина пользователя")
    public void fillAndSubmitLoginForm() {
        waitForLoginFormHeader();
        setEmail(TEST_EMAIL);
        setPassword(TEST_PASSWORD);
        clickLoginButton();
    }

    @Step("Проверить успешный вход в аккаунт")
    public void verifySuccessfulLogin() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.urlToBe(BASE_PAGE_URL));
        assertEquals(BASE_PAGE_URL, driver.getCurrentUrl(), "Не удалось войти в аккаунт");
    }
}
