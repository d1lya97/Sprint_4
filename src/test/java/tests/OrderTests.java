package tests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import pages.MainPage;
import pages.OrderPage;

@RunWith(Parameterized.class)
public class OrderTests {
    private WebDriver driver;
    private MainPage mainPage;
    private OrderPage orderPage;

    // Параметры для тестов
    private String firstName;
    private String lastName;
    private String address;
    private String metro;
    private String phone;
    private String date;
    private String color;
    private String comment;
    private String orderButtonLocation; // "top" или "bottom"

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
        return new Object[][] {
                // Первый набор данных - верхняя кнопка
                {"Иван", "Петров", "ул. Ленина, д. 1", "Парк культуры", "89001234567", "2025-01-01", "black", "Позвоните за 5 минут", "top"},
                // Второй набор данных - нижняя кнопка
                {"Елена", "Смирнова", "ул. Гагарина, д. 10", "Маяковская", "89009876543", "2025-02-15", "grey", "Домофон не работает", "bottom"},
                // Третий набор данных (дополнительный)
                {"Алексей", "Иванов", "пр. Мира, д. 5", "Киевская", "89005554433", "2025-03-10", "black", "Жду на первом этаже", "top"}
        };
    }

    @Before
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage");
        driver = new ChromeDriver(options);
        driver.get("https://qa-scooter.praktikum-services.ru/");

        mainPage = new MainPage(driver);
        orderPage = new OrderPage(driver);

        // Принимаем куки
        mainPage.acceptCookies();
    }

    @Test
    public void testCreateOrder() {
        // Нажимаем кнопку заказа (верхнюю или нижнюю)
        if (orderButtonLocation.equals("top")) {
            mainPage.clickTopOrderButton();
        } else {
            mainPage.clickBottomOrderButton();
        }

        // Оформляем заказ
        orderPage.createOrder(firstName, lastName, address, metro, phone, date, color, comment);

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