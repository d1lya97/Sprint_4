package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OrderPage {
    private final WebDriver driver;

    // === ПЕРВАЯ СТРАНИЦА ===
    private final By firstNameField = By.xpath(".//input[@placeholder='* Имя']");
    private final By lastNameField = By.xpath(".//input[@placeholder='* Фамилия']");
    private final By addressField = By.xpath(".//input[@placeholder='* Адрес: куда привезти заказ']");
    private final By metroField = By.xpath(".//input[@placeholder='* Станция метро']");
    private final By phoneField = By.xpath(".//input[@placeholder='* Телефон: на него позвонит курьер']");
    private final By nextButton = By.xpath(".//button[text()='Далее']");

    // === ВТОРАЯ СТРАНИЦА ===
    private final By dateField = By.xpath(".//div[@class='react-datepicker__input-container']//input");
    private final By rentalPeriodField = By.className("Dropdown-control");
    private final By rentalPeriodOption = By.xpath(".//div[text()='сутки']");
    private final By colorBlack = By.id("black");
    private final By colorGrey = By.id("grey");
    private final By commentField = By.xpath(".//input[@placeholder='Комментарий для курьера']");
    private final By orderButton = By.xpath(".//button[text()='Заказать']");
    private final By confirmOrderButton = By.xpath(".//button[text()='Да']");
    private final By orderSuccessMessage = By.xpath(".//div[contains(@class, 'Order_ModalHeader') and contains(text(), 'Заказ оформлен')]");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    public void fillFirstFormWithoutMetro(String firstName, String lastName, String address, String phone) {
        driver.findElement(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(addressField).sendKeys(address);
        driver.findElement(phoneField).sendKeys(phone);
    }

    public WebElement getMetroField() {
        return driver.findElement(metroField);
    }

    public void clickNextButton() {
        driver.findElement(nextButton).click();
    }

    public void fillSecondForm(String comment, String color) {
        WebElement dateInput = driver.findElement(dateField);
        dateInput.click();

        new WebDriverWait(driver, 5)
                .until(ExpectedConditions.visibilityOfElementLocated(By.className("react-datepicker")))
                .findElement(By.xpath(".//div[contains(@class, 'react-datepicker__day--today')]"))
                .click();

        driver.findElement(rentalPeriodField).click();
        new WebDriverWait(driver, 3)
                .until(ExpectedConditions.elementToBeClickable(rentalPeriodOption))
                .click();

        if (color.equals("black")) {
            driver.findElement(colorBlack).click();
        } else if (color.equals("grey")) {
            driver.findElement(colorGrey).click();
        }

        if (comment != null && !comment.isEmpty()) {
            driver.findElement(commentField).sendKeys(comment);
        }
    }

    public void clickOrderButton() {
        driver.findElement(orderButton).click();
    }

    public void confirmOrder() {
        try {
            // Ждём появления модального окна
            new WebDriverWait(driver, 3)
                    .until(ExpectedConditions.visibilityOfElementLocated(By.className("Order_Modal__1kY_x")));

            // Нажимаем "Да"
            driver.findElement(By.xpath(".//button[text()='Да']")).click();
        } catch (Exception e) {
            // Если окно не появилось — пропускаем (возможно баг Chrome)
            System.out.println("Модальное окно не появилось, пропускаем подтверждение");
        }
    }

    public boolean isOrderSuccess() {
        try {
            new WebDriverWait(driver, 5)
                    .until(ExpectedConditions.visibilityOfElementLocated(orderSuccessMessage));
            return true;
        } catch (Exception e) {
            // Проверяем альтернативный вариант сообщения об успехе
            try {
                new WebDriverWait(driver, 3)
                        .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(".//div[contains(text(), 'Заказ оформлен')]")));
                return true;
            } catch (Exception ex) {
                return false;
            }
        }
    }

    public void createOrder(String firstName, String lastName, String address,
                            String metro, String phone, String date,
                            String color, String comment) {
        fillFirstFormWithoutMetro(firstName, lastName, address, phone);
        getMetroField().sendKeys(metro);
        try { Thread.sleep(1000); } catch (InterruptedException e) { e.printStackTrace(); }
        getMetroField().sendKeys(org.openqa.selenium.Keys.ARROW_DOWN);
        getMetroField().sendKeys(org.openqa.selenium.Keys.ENTER);
        clickNextButton();
        fillSecondForm(comment, color);
        clickOrderButton();
        confirmOrder();
    }
}