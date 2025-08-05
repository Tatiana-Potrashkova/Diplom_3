package model;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PersonalAccountPage {

    private static final String LOGIN_PAGE_URL = "https://stellarburgers.nomoreparties.site/login";

    // Сссылка Профиль
    private By profileLink = By.xpath(".//a[text()='Профиль']");
    // Кнопка Выход
    private By exitButton = By.xpath(".//button[text()='Выход']");

    private WebDriver driver;

    public PersonalAccountPage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Ожидание загрузки формы Личный кабинет")
    public void waitForPersonalAccountPage() {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(profileLink));
    }

    @Step("Нажать на кнопку Выход")
    public void clickExitLink() {
        driver.findElement(exitButton).click();
    }

    @Step("Проверить успешный выход из аккаунта")
    public void verifySuccessfulLogout() {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.urlToBe(LOGIN_PAGE_URL));
        assertEquals(LOGIN_PAGE_URL, driver.getCurrentUrl(), "Не удалось выйти из аккаунта");
    }
}
