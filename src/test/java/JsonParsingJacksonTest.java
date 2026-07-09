import com.fasterxml.jackson.databind.ObjectMapper;
import model.Order;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.io.InputStream;

public class JsonParsingJacksonTest {

    private final ClassLoader cl = JsonParsingJacksonTest.class.getClassLoader();

    @Test
    void jsonParsingWithJacksonTest() throws Exception {
        ObjectMapper objectMapper = new ObjectMapper();

        try (InputStream is = cl.getResourceAsStream("order.json")) {
            Assertions.assertNotNull(is, "Файл order.json не найден в resources");

            Order order = objectMapper.readValue(is, Order.class);

            Assertions.assertEquals(10457, order.getOrderId());
            Assertions.assertEquals("PAID", order.getStatus());
            Assertions.assertEquals(25990.50, order.getTotalPrice());

            Assertions.assertEquals("Ivan", order.getCustomer().getFirstName());
            Assertions.assertEquals("Petrov", order.getCustomer().getLastName());
            Assertions.assertEquals("ivan.petrov@example.com", order.getCustomer().getEmail());
            Assertions.assertEquals("+79991234567", order.getCustomer().getPhone());

            Assertions.assertEquals("Moscow", order.getDelivery().getCity());
            Assertions.assertEquals("Lenina", order.getDelivery().getStreet());
            Assertions.assertEquals("15", order.getDelivery().getHouse());
            Assertions.assertEquals(42, order.getDelivery().getApartment());
            Assertions.assertEquals("2025-02-15", order.getDelivery().getDeliveryDate());

            Assertions.assertEquals(3, order.getItems().size());

            Assertions.assertEquals("Wireless Mouse", order.getItems().get(0).getName());
            Assertions.assertEquals("Electronics", order.getItems().get(0).getCategory());
            Assertions.assertEquals(1990.50, order.getItems().get(0).getPrice());
            Assertions.assertEquals(2, order.getItems().get(0).getQuantity());
            Assertions.assertTrue(order.getItems().get(0).isAvailable());

            Assertions.assertEquals("Mechanical Keyboard", order.getItems().get(1).getName());
            Assertions.assertEquals("Electronics", order.getItems().get(1).getCategory());
            Assertions.assertEquals(7500.00, order.getItems().get(1).getPrice());
            Assertions.assertEquals(1, order.getItems().get(1).getQuantity());
            Assertions.assertTrue(order.getItems().get(1).isAvailable());

            Assertions.assertEquals("USB-C Cable", order.getItems().get(2).getName());
            Assertions.assertEquals("Accessories", order.getItems().get(2).getCategory());
            Assertions.assertEquals(999.50, order.getItems().get(2).getPrice());
            Assertions.assertEquals(3, order.getItems().get(2).getQuantity());
            Assertions.assertFalse(order.getItems().get(2).isAvailable());
        }
    }
}