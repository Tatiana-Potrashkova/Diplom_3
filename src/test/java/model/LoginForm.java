package model;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginForm {

    // Заголовок формы Входа
    private By loginFormHeader = By.xpath(".//h2[text()='Вход']");
    // Поле ввода Email
    private By emailField = By.xpath(".//label[text()='Email']");
    // Поле ввода Пароль
    private By passwordField = By.xpath(".//label[text()='Пароль']");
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

    @Step("Шаг - ожидание загрузки формы Входа")
    public void waitForLoginFormHeader() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(loginFormHeader));
    }

    @Step("Шаг - ввод email в форме Входа")
    public void setEmail(String email) {
        driver.findElement(emailField).sendKeys(email);
    }

    @Step("Шаг - ввод пароля в форме Входа")
    public void setPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    @Step("Шаг - нажать на кнопку Войти")
    public void clickLoginButton() {
        driver.findElement(loginButton).click();
    }

    @Step("Шаг - нажать на ссылку Зарегистрироваться")
    public void clickRegisterLink() {
        driver.findElement(registerLink).click();
    }

    @Step("Шаг - нажать на ссылку Восстановить пароль")
    public void clickRecoverPasswordLink() {
        driver.findElement(recoverPasswordLink).click();
    }
}
