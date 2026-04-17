import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.hamcrest.Matchers.*;

public class OrderListTest extends BaseTest {

    private OrderSteps orderSteps;

    @BeforeEach
    public void setup() {
        orderSteps = new OrderSteps();
    }

    @Test
    @DisplayName("В теле ответа возвращается список заказов")
    public void shouldReturnOrdersList() {
        Response response = orderSteps.getOrderList();

        response.then()
                .statusCode(200)
                // Проверяем, что поле orders не пустое и возвращается именно списком
                .body("orders", is(notNullValue()))
                .body("orders", instanceOf(java.util.List.class));
    }
}