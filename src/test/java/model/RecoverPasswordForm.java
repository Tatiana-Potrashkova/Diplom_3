package model;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RecoverPasswordForm {

    private static final String RECOVER_PASSWORD_PAGE_URL = "https://stellarburgers.nomoreparties.site/forgot-password";

    // Заголовок формы Восстановления пароля
    private By recoverPasswordFormHeader = By.xpath(".//h2[text()='Восстановление пароля']");
    // Ссылка Войти
    private By loginLink = By.className("Auth_link__1fOlj");

    private WebDriver driver;

    public RecoverPasswordForm(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Открыть страницу восстановления пароля")
    public void openRecoverPasswordPage() {
        driver.get(RECOVER_PASSWORD_PAGE_URL);
    }

    @Step("Ожидание загрузки формы Восстановления пароля")
    public void waitForRecoverPasswordFormHeader() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.visibilityOfElementLocated(recoverPasswordFormHeader));
    }

    @Step("Нажать на ссылку Войти")
    public void clickLoginLink() {
        driver.findElement(loginLink).click();
    }
}
