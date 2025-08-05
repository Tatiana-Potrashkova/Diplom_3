package model;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class HomePage {

    private static final String BASE_PAGE_URL = "https://stellarburgers.nomoreparties.site/";

    // Кнопка Войти в аккаунт
    private By loginAccountButton = By.xpath(".//button[text()='Войти в аккаунт']");
    // Таб Булки
    private By bunsTab = By.xpath(".//span[text()='Булки']/parent::div");
    // Таб Соусы
    private By saucesTab = By.xpath(".//span[text()='Соусы']");
    // Таб Начинки
    private By fillingsTab = By.xpath(".//span[text()='Начинки']");
    // Текст выбранного таба
    private By currentSelectedTabText = By.xpath(".//div[contains(@class, 'tab_tab_type_current')]/span");
    // Заголовок Булки в конструкторе
    private By bunsHeader = By.xpath(".//h2[text()='Булки']");
    // Заголовок Соусы в конструкторе
    private By sauceHeader = By.xpath(".//h2[text()='Соусы']");
    // Заголовок Начинки в конструкторе
    private By fillingsHeader = By.xpath(".//h2[text()='Начинки']");

    private WebDriver driver;


    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Открыть главную страницу")
    public void openMainPage() {
        driver.get(BASE_PAGE_URL);
    }

    @Step("Нажать на кнопку Войти в аккаунт")
    public void clickLoginAccountButton() {
        driver.findElement(loginAccountButton).click();
    }

    @Step("Нажать на таб Булки")
    public void clickBunsTab() {
        driver.findElement(bunsTab).click();
    }

    @Step("Нажать на таб Соусы")
    public void clickSauceTab() {
        driver.findElement(saucesTab).click();
    }

    @Step("Нажать на таб Начинки")
    public void clickFillingsTab() {
        driver.findElement(fillingsTab).click();
    }

    // Вернуть текст выбранного раздела
    public WebElement getSelectedTabText() {
        return driver.findElement(currentSelectedTabText);
    }

    // Вернуть заголовок Булки
    public WebElement getBunsHeader() {
        return driver.findElement(bunsHeader);
    }

    // Вернуть заголовок Соусы
    public WebElement getSaucesHeader() {
        return driver.findElement(sauceHeader);
    }

    // Вернуть заголовок Начинки
    public WebElement getFillingsHeader() {
        return driver.findElement(fillingsHeader);
    }

    @Step("Ожидание смены таба конструктора")
    public void waitingChangingTab(String tabName) {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.textToBe(currentSelectedTabText, tabName));

        WebElement sectionHeader;
        switch (tabName) {
            case "Булки":
                sectionHeader = driver.findElement(bunsHeader);
                break;
            case "Соусы":
                sectionHeader = driver.findElement(sauceHeader);
                break;
            case "Начинки":
                sectionHeader = driver.findElement(fillingsHeader);
                break;
            default:
                throw new IllegalArgumentException("Неизвестный раздел: " + tabName);
        }

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> isElementAtTopOfViewport(sectionHeader));
    }

    // Ожидание прокрутки к заголовку
    private boolean isElementAtTopOfViewport(WebElement element) {
        return (Boolean) ((JavascriptExecutor) driver).executeScript(
                "const rect = arguments[0].getBoundingClientRect();" +
                        "return rect.top >= 0 && rect.top <= window.innerHeight / 3;",
                element
        );
    }

    @Step("Проверка видимости элемента")
    public boolean isElementVisibleInViewport(WebElement element) {
        return (Boolean) ((JavascriptExecutor) driver).executeScript(
                "const elem = arguments[0];" +
                        "const rect = elem.getBoundingClientRect();" +
                        "return (" +
                        "  rect.top >= 0 && " +
                        "  rect.left >= 0 && " +
                        "  rect.bottom <= window.innerHeight && " +
                        "  rect.right <= window.innerWidth" +
                        ");",
                element
        );
    }

    @Step("Проверить, что выделен выбранный таб")
    public void verifySelectedTab(String selectedTab) {
        assertEquals(selectedTab, getSelectedTabText().getText());
    }

    @Step("Проверить, что заголовок раздела Булки находится в зоне видимости")
    public void verifyVisibilityOfBunsTab() {
        assertTrue(isElementVisibleInViewport(getBunsHeader()),
                "Заголовок раздела 'Булки' должен быть виден на экране");
    }

    @Step("Проверить, что заголовок раздела Соусы находится в зоне видимости")
    public void verifyVisibilityOfSaucesTab() {
        assertTrue(isElementVisibleInViewport(getSaucesHeader()),
                "Заголовок раздела 'Соусы' должен быть виден на экране");
    }

    @Step("Проверить, что заголовок раздела Начинки находится в зоне видимости")
    public void verifyVisibilityOfFillingsTab() {
        assertTrue(isElementVisibleInViewport(getFillingsHeader()),
                "Заголовок раздела 'Начинки' должен быть виден на экране");
    }
}