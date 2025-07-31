package model;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterForm {

    // Заголовок формы Регистрации
    private By registerFormHeader = By.xpath(".//h2[text()='Регистрация']");
    // Поле ввода Имя
    private By nameField = By.xpath(".//label[text()='Имя']");
    // Поле ввода Email
    private By emailField = By.xpath(".//label[text()='Email']");
    // Поле ввода Пароль
    private By passwordField = By.xpath(".//label[text()='Пароль']");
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

    @Step("Шаг - ожидание загрузки формы Регистрации")
    public void waitForRegisterFormHeader() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(registerFormHeader));
    }

    @Step("Шаг - ввод имени в форме Регистрации")
    public void setName(String name) {
        driver.findElement(nameField).sendKeys(name);
    }

    @Step("Шаг - ввод email в форме Регистрации")
    public void setEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    @Step("Шаг - ввод пароля в форме Регистрации")
    public void setPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    @Step("Шаг - нажать на кнопку Зарегистрироваться")
    public void clickRegisterButton() {
        driver.findElement(registerButton).click();
    }

    @Step("Шаг - нажать на ссылку Войти")
    public void clickLoginLink() {
        driver.findElement(loginLink).click();
    }

    @Step("Шаг - получить текст ошибки")
    public String getErrorTextPasswordField() {
        return driver.findElement(errorTextPasswordField).getText();
    }

}
