package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class OrderPage {
    private WebDriver driver;

    // Локаторы для формы заказа (первая страница)
    private By firstNameField = By.xpath("//input[@placeholder='* Имя']");
    private By lastNameField = By.xpath("//input[@placeholder='* Фамилия']");
    private By addressField = By.xpath("//input[@placeholder='* Адрес: куда привезти заказ']");
    private By metroField = By.xpath("//input[@placeholder='* Станция метро']");
    private By phoneField = By.xpath("//input[@placeholder='* Телефон: на него позвонит курьер']");
    private By nextButton = By.xpath("//button[text()='Далее']");

    // Локаторы для второй страницы формы
    private By dateField = By.xpath("//input[@placeholder='* Когда привезти самокат']");
    private By rentalPeriodField = By.className("Dropdown-arrow");
    private By rentalPeriodOption = By.xpath("//div[text()='сутки']");
    private By colorBlack = By.id("black");
    private By colorGrey = By.id("grey");
    private By commentField = By.xpath("//input[@placeholder='Комментарий для курьера']");
    private By orderButton = By.xpath("//div[@class='Order_Buttons__1xGrp']/button[text()='Заказать']");
    private By confirmOrderButton = By.xpath("//button[text()='Да']");
    private By orderSuccessMessage = By.xpath("//div[contains(@class, 'Order_ModalHeader') and contains(text(), 'Заказ оформлен')]");

    public OrderPage(WebDriver driver) {
        this.driver = driver;
    }

    // Заполнить первую страницу формы
    public void fillFirstForm(String firstName, String lastName, String address, String metro, String phone) {
        driver.findElement(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(addressField).sendKeys(address);

        // Выбор станции метро
        driver.findElement(metroField).click();
        new WebDriverWait(driver, 3)
                .until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//div[contains(@class, 'Order_SelectOption') and text()='" + metro + "']")))
                .click();

        driver.findElement(phoneField).sendKeys(phone);
        driver.findElement(nextButton).click();
    }

    // Заполнить вторую страницу формы
    public void fillSecondForm(String date, String comment, String color) {
        // Дата
        driver.findElement(dateField).click();
        // Ждём появления календаря
        new WebDriverWait(driver, 3)
                .until(ExpectedConditions.visibilityOfElementLocated(By.className("react-datepicker")))
                .findElement(By.xpath("//div[contains(@class, 'react-datepicker__day--selected')]")).click();

        // Период аренды
        driver.findElement(rentalPeriodField).click();
        new WebDriverWait(driver, 3)
                .until(ExpectedConditions.elementToBeClickable(rentalPeriodOption)).click();

        // Цвет самоката
        if (color.equals("black")) {
            driver.findElement(colorBlack).click();
        } else if (color.equals("grey")) {
            driver.findElement(colorGrey).click();
        }

        // Комментарий
        if (comment != null && !comment.isEmpty()) {
            driver.findElement(commentField).sendKeys(comment);
        }
    }

    // Нажать "Заказать"
    public void clickOrderButton() {
        driver.findElement(orderButton).click();
    }

    // Подтвердить заказ
    public void confirmOrder() {
        new WebDriverWait(driver, 3)
                .until(ExpectedConditions.elementToBeClickable(confirmOrderButton)).click();
    }

    // Проверить, что заказ оформлен
    public boolean isOrderSuccess() {
        try {
            new WebDriverWait(driver, 5)
                    .until(ExpectedConditions.visibilityOfElementLocated(orderSuccessMessage));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Полный метод для оформления заказа
    public void createOrder(String firstName, String lastName, String address,
                            String metro, String phone, String date,
                            String color, String comment) {
        fillFirstForm(firstName, lastName, address, metro, phone);
        fillSecondForm(date, comment, color);
        clickOrderButton();
        confirmOrder();
    }
}