package tests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.MainPage;
import pages.OrderPage;

@RunWith(Parameterized.class)
public class OrderTests {
    private WebDriver driver;
    private MainPage mainPage;
    private OrderPage orderPage;

    private final String firstName;
    private final String lastName;
    private final String address;
    private final String metro;
    private final String phone;
    private final String date;
    private final String color;
    private final String comment;
    private final String orderButtonLocation;

    public OrderTests(String firstName, String lastName, String address,
                      String metro, String phone, String date,
                      String color, String comment, String orderButtonLocation) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.metro = metro;
        this.phone = phone;
        this.date = date;
        this.color = color;
        this.comment = comment;
        this.orderButtonLocation = orderButtonLocation;
    }

    @Parameterized.Parameters
    public static Object[][] getOrderData() {
        return new Object[][]{
                {"Иван", "Петров", "ул. Ленина, д. 1", "Парк культуры", "89001234567", "01.01.2025", "black", "Позвоните за 5 минут", "top"},
                {"Елена", "Смирнова", "ул. Гагарина, д. 10", "Маяковская", "89009876543", "15.02.2025", "grey", "Домофон не работает", "bottom"}
        };
    }

    @Before
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "chromedriver");

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        driver.get("https://qa-scooter.praktikum-services.ru/");

        mainPage = new MainPage(driver);
        orderPage = new OrderPage(driver);
        mainPage.acceptCookies();
    }

    @Test
    public void testCreateOrder() {
        // Нажимаем кнопку "Заказать"
        if (orderButtonLocation.equals("top")) {
            mainPage.clickTopOrderButton();
        } else {
            mainPage.clickBottomOrderButton();
        }

        // Заполняем первую страницу (без метро)
        orderPage.fillFirstFormWithoutMetro(firstName, lastName, address, phone);

        WebElement metroInput = orderPage.getMetroField();
        metroInput.sendKeys(metro);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        metroInput.sendKeys(Keys.ARROW_DOWN);
        metroInput.sendKeys(Keys.ENTER);

        // Нажимаем "Далее"
        orderPage.clickNextButton();

        // Заполняем вторую страницу
        orderPage.fillSecondForm(comment, color);
        orderPage.clickOrderButton();
        orderPage.confirmOrder();

        // Проверяем, что заказ оформлен
        org.junit.Assert.assertTrue("Заказ не был оформлен", orderPage.isOrderSuccess());
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}