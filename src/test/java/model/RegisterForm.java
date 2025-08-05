package model;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.locators.RelativeLocator.with;

public class RegisterForm {

    private static final String REGISTER_PAGE_URL = "https://stellarburgers.nomoreparties.site/register";

    // Заголовок формы Регистрации
    private By registerFormHeader = By.xpath(".//h2[text()='Регистрация']");
    // Поле ввода Имя
    private By nameField = with(By.xpath(".//input[@class='text input__textfield text_type_main-default']")).near(By.xpath(".//label[text()='Имя']"));
    // Поле ввода Email
    private By emailField = with(By.xpath(".//input[@class='text input__textfield text_type_main-default']")).near(By.xpath(".//label[text()='Email']"));
    // Поле ввода Пароль
    private By passwordField = with(By.xpath(".//input[@class='text input__textfield text_type_main-default']")).near(By.xpath(".//label[text()='Пароль']"));
    // Кнопка Зарегистрироваться
    private By registerButton = By.xpath(".//button[text()='Зарегистрироваться']");
    // Ссылка Войти
    private By loginLink = By.className("Auth_link__1fOlj");
    // Ошибка поля ввода Пароль
    private By errorTextPasswordField = By.xpath(".//p[@class='input__error text_type_main-default' and text()='Некорректный пароль']");

    private WebDriver driver;

    public RegisterForm(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Открыть страницу регистрации")
    public void openRegisterPage() {
        driver.get(REGISTER_PAGE_URL);
    }

    @Step("Ожидание загрузки формы Регистрации")
    public void waitForRegisterFormHeader() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(registerFormHeader));
    }

    @Step("Ввести имя в форме Регистрации")
    public void setName(String name) {
        driver.findElement(nameField).sendKeys(name);
    }

    @Step("Ввести email в форме Регистрации")
    public void setEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    @Step("Ввести пароль в форме Регистрации")
    public void setPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    @Step("Нажать на кнопку Зарегистрироваться")
    public void clickRegisterButton() {
        driver.findElement(registerButton).click();
    }

    @Step("Нажать на ссылку Войти")
    public void clickLoginLink() {
        driver.findElement(loginLink).click();
    }

    @Step("Получить текст ошибки")
    public String getErrorTextPasswordField() {
        return driver.findElement(errorTextPasswordField).getText();
    }
}
