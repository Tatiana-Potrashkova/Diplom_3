package model;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Header {

    // Лого Stellar Burgers
    private By logoStellarBurgers = By.xpath(".//div[@class='AppHeader_header__logo__2D0X2']");
    // Кнопка Личный кабинет
    private By personalAccountButton = By.xpath(".//p[text()='Личный Кабинет']");
    // Кнопка Конструктор
    private By constructorButton = By.xpath(".//p[text()='Конструктор']");

    private WebDriver driver;

    public Header(WebDriver driver) {
        this.driver = driver;
    }

    @Step("Нажать на логотип Stellar Burgers")
    public void clickLogoStellarBurgers() {
        driver.findElement(logoStellarBurgers).click();
    }

    @Step("Нажать на кнопку Личный кабинет")
    public void clickPersonalAccountButton() {
        driver.findElement(personalAccountButton).click();
    }

    @Step("Нажать на кнопку Конструктор")
    public void clickConstructorButton() {
        driver.findElement(constructorButton).click();
    }
}
