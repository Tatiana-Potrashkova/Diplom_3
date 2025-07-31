package model;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePageStellarBurgers {
    // Лого Stellar Burgers
    private By logoStellarBurgers = By.xpath(".//div[@class='AppHeader_header__logo__2D0X2']");
    // Кнопка Войти в аккаунт
    private By loginAccountButton = By.xpath(".//button[text()='Войти в аккаунт']");
    // Кнопка Личный кабинет
    private By personalAccountButton = By.xpath(".//p[text()='Личный Кабинет']");
    // Кнопка Конструктор
    private By constructorButton = By.xpath(".//p[text()='Конструктор']");
    // Раздел Булки
    private By bunsTab = By.xpath(".//span[text()='Булки']");
    // Раздел Соусы
    private By sauceTab = By.xpath(".//span[text()='Соусы']");
    // Раздел Начинки
    private By fillingsTab = By.xpath(".//span[text()='Начинки']");

    private WebDriver driver;


    public HomePageStellarBurgers(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Шаг - нажать на логотип Stellar Burgers")
    public void clickLogoStellarBurgers() {
        driver.findElement(logoStellarBurgers).click();
    }

    @Step("Шаг - нажать на кнопку Войти в аккаунт")
    public void clickLoginAccountButton() {
        driver.findElement(loginAccountButton).click();
    }

    @Step("Шаг - нажать на кнопку Конструктор")
    public void clickConstructorButton() {
        driver.findElement(constructorButton).click();
    }

    @Step("Шаг - нажать на кнопку Личный кабинет")
    public void clickPersonalAccountButton() {
        driver.findElement(personalAccountButton).click();
    }

    @Step("Шаг - нажать на раздел Булки")
    public void clickBunsTab() {
        driver.findElement(bunsTab).click();
    }

    @Step("Шаг - нажать на раздел Соусы")
    public void clickSauceTab() {
        driver.findElement(sauceTab).click();
    }

    @Step("Шаг - нажать на раздел Начинки")
    public void clickFillingsTab() {
        driver.findElement(fillingsTab).click();
    }
}
