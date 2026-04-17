import io.qameta.allure.Step;
import io.restassured.response.Response;
import java.util.HashMap;
import java.util.Map;
import static io.restassured.RestAssured.given;

public class CourierSteps {

    @Step("Создание курьера")
    public Response createCourier(String login, String password, String firstName) {
        Map<String, String> body = new HashMap<>();
        if (login != null) body.put("login", login);
        if (password != null) body.put("password", password);
        if (firstName != null) body.put("firstName", firstName);

        return given()
                .body(body)
                .post("/api/v1/courier");
    }

    @Step("Логин курьера")
    public Response loginCourier(String login, String password) {
        Map<String, String> body = new HashMap<>();
        body.put("login", login);
        body.put("password", password);

        return given()
                .body(body)
                .post("/api/v1/courier/login");
    }

    @Step("Удаление курьера")
    public Response deleteCourier(Integer id) {
        return given()
                .delete("/api/v1/courier/" + id);
    }
}