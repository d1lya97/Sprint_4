package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MainPage {
    private WebDriver driver;

    // Локаторы для главной страницы
    // Кнопка "Заказать" вверху
    private By topOrderButton = By.xpath("//div[@class='Header_Nav__AGCXC']//button[text()='Заказать']");
    // Кнопка "Заказать" внизу
    private By bottomOrderButton = By.xpath("//div[@class='Home_FinishButton__1_cWm']/button");
    // Кнопка "Принять куки"
    private By acceptCookiesButton = By.id("rcc-confirm-button");
    // Заголовок страницы
    private By mainHeader = By.xpath("//h1[contains(text(), 'Самокат')]");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    // Нажать кнопку "Принять куки"
    public void acceptCookies() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 3);
            wait.until(ExpectedConditions.elementToBeClickable(acceptCookiesButton)).click();
        } catch (Exception e) {
            // Если кнопка не появилась, просто продолжаем
        }
    }

    // Нажать верхнюю кнопку "Заказать"
    public void clickTopOrderButton() {
        new WebDriverWait(driver, 5)
                .until(ExpectedConditions.elementToBeClickable(topOrderButton)).click();
    }

    // Нажать нижнюю кнопку "Заказать"
    public void clickBottomOrderButton() {
        // Скроллим до нижней кнопки
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);",
                        driver.findElement(bottomOrderButton));
        new WebDriverWait(driver, 5)
                .until(ExpectedConditions.elementToBeClickable(bottomOrderButton)).click();
    }
}