package tests;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import pages.MainPage;
import pages.OrderPage;

@RunWith(Parameterized.class)
public class OrderTests extends BaseTest {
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

    @Test
    public void testCreateOrder() {
        MainPage mainPage = new MainPage(driver);
        mainPage.acceptCookies();

        if (orderButtonLocation.equals("top")) {
            mainPage.clickTopOrderButton();
        } else {
            mainPage.clickBottomOrderButton();
        }

        OrderPage orderPage = new OrderPage(driver);
        orderPage.fillFirstFormWithoutMetro(firstName, lastName, address, phone);
        orderPage.selectMetro(metro);
        orderPage.clickNextButton();
        orderPage.fillSecondForm(comment, color);
        orderPage.clickOrderButton();
        orderPage.confirmOrder();

        org.junit.Assert.assertTrue("Заказ не был оформлен", orderPage.isOrderSuccess());
    }
}