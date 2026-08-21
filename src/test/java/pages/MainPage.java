package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MainPage {
    private WebDriver driver;

    private final By topOrderButton = By.xpath("//div[@class='Header_Nav__AGCXC']//button[text()='Заказать']");
    private final By bottomOrderButton = By.xpath("//div[@class='Home_FinishButton__1_cWm']/button");
    private final By acceptCookiesButton = By.id("rcc-confirm-button");

    public MainPage(WebDriver driver) {
        this.driver = driver;
    }

    public void acceptCookies() {
        try {
            new WebDriverWait(driver, 3)
                    .until(ExpectedConditions.elementToBeClickable(acceptCookiesButton)).click();
        } catch (Exception e) {
            // Кнопка может не появиться
        }
    }

    public void clickTopOrderButton() {
        new WebDriverWait(driver, 5)
                .until(ExpectedConditions.elementToBeClickable(topOrderButton)).click();
    }

    public void clickBottomOrderButton() {
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);",
                        driver.findElement(bottomOrderButton));
        new WebDriverWait(driver, 5)
                .until(ExpectedConditions.elementToBeClickable(bottomOrderButton)).click();
    }

    // === МЕТОДЫ ДЛЯ FAQ (исправление замечания ревьюера) ===
    public void clickFAQQuestion(int index) {
        String xpath = String.format("//div[@id='accordion__heading-%d']", index);
        // Скроллим до вопроса
        ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView(true);",
                        driver.findElement(By.xpath(xpath)));
        new WebDriverWait(driver, 3)
                .until(ExpectedConditions.elementToBeClickable(By.xpath(xpath))).click();
    }

    public String getFAQAnswer(int index) {
        String xpath = String.format("//div[@id='accordion__panel-%d']", index);
        return new WebDriverWait(driver, 3)
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)))
                .getText();
    }
}