import io.restassured.response.Response;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.notNullValue;

public class CourierLoginTest extends BaseTest {

    private CourierSteps steps;
    private Integer courierId;
    private final String login = "auth_test_login_101";
    private final String password = "password123";

    @BeforeEach
    public void setup() {
        steps = new CourierSteps();
        // Создаем курьера для тестов авторизации
        steps.createCourier(login, password, "Svetlana");
    }

    @AfterEach
    public void tearDown() {
        // Если авторизация прошла успешно, id будет получен в тесте
        // Если нет — получаем его принудительно для удаления
        if (courierId == null) {
            Response loginResponse = steps.loginCourier(login, password);
            if (loginResponse.statusCode() == 200) {
                courierId = loginResponse.path("id");
            }
        }
        steps.deleteCourier(courierId);
    }

    @Test
    @DisplayName("Курьер может успешно авторизоваться (возвращается id)")
    public void courierCanLoginSuccess() {
        Response response = steps.loginCourier(login, password);

        response.then()
                .statusCode(200)
                .body("id", notNullValue());

        courierId = response.path("id");
    }

    @Test
    @DisplayName("Ошибка при входе с неправильным паролем")
    public void loginWithWrongPasswordFails() {
        steps.loginCourier(login, "wrong_pass")
                .then()
                .statusCode(404)
                .body("message", is("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Ошибка при входе с несуществующим логином")
    public void loginWithNonExistentUserFails() {
        steps.loginCourier("never_existed_login_999", password)
                .then()
                .statusCode(404)
                .body("message", is("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Ошибка при отсутствии поля login")
    public void loginWithoutFieldFails() {
        steps.loginCourier(null, password)
                .then()
                .statusCode(400)
                .body("message", is("Недостаточно данных для входа"));
    }

    @Test
    @DisplayName("Ошибка при передаче пустого пароля")
    public void loginWithEmptyPasswordFails() {
        steps.loginCourier(login, "")
                .then()
                .statusCode(400)
                .body("message", is("Недостаточно данных для входа"));
    }
}