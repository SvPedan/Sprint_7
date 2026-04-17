import io.qameta.allure.Step;
import io.restassured.response.Response;
import java.util.List;
import java.util.Map;
import static io.restassured.RestAssured.given;

public class OrderSteps {

    @Step("Создание заказа")
    public Response createOrder(List<String> color) {
        // Формируем тело заказа через Map
        Map<String, Object> body = Map.of(
                "firstName", "Svetlana",
                "lastName", "Aksenova",
                "address", "Moscow, 101",
                "metroStation", 4,
                "phone", "+79991112233",
                "rentTime", 5,
                "deliveryDate", "2024-10-10",
                "comment", "No eggs, please",
                "color", color
        );

        return given()
                .body(body)
                .post("/api/v1/orders");
    }

    @Step("Получение списка заказов")
    public Response getOrderList() {
        return given()
                .get("/api/v1/orders");
    }
}