import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.hamcrest.Matchers.is;

public class CourierCreateTest extends BaseTest {

    private CourierSteps steps;
    private Integer courierId;

    @BeforeEach
    public void setup() {
        steps = new CourierSteps();
    }

    @AfterEach
    public void tearDown() {
        if (courierId != null) {
            steps.deleteCourier(courierId);
        }
    }

    @Test
    @DisplayName("Курьера можно создать: код 201 и ok: true")
    public void courierCanBeCreated() {
        Response response = steps.createCourier("sks_test_login", "pass123", "Sveta");
        response.then().statusCode(201).body("ok", is(true));

        // Авторизуемся, чтобы получить ID для удаления
        courierId = steps.loginCourier("sks_test_login", "pass123")
                .path("id");
    }

    @Test
    @DisplayName("Нельзя создать двух одинаковых курьеров")
    public void cannotCreateTwoIdenticalCouriers() {
        String login = "duplicate_test";
        String pass = "pass123";

        steps.createCourier(login, pass, "User");
        courierId = steps.loginCourier(login, pass).path("id");

        // Пытаемся создать дубликат
        steps.createCourier(login, pass, "User")
                .then().statusCode(409)
                .body("message", is("Этот логин уже используется. Попробуйте другой."));
    }

    @Test
    @DisplayName("Ошибка при создании курьера без логина")
    public void cannotCreateCourierWithoutLogin() {
        steps.createCourier(null, "pass123", "Sveta")
                .then().statusCode(400)
                .body("message", is("Недостаточно данных для создания учетной записи"));
    }

    @Test
    @DisplayName("Ошибка при создании курьера без пароля")
    public void cannotCreateCourierWithoutPassword() {
        steps.createCourier("only_login", null, "Sveta")
                .then().statusCode(400)
                .body("message", is("Недостаточно данных для создания учетной записи"));
    }
}