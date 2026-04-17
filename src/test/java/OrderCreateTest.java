import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.List;
import java.util.stream.Stream;
import static org.hamcrest.Matchers.notNullValue;

public class OrderCreateTest extends BaseTest {

    private OrderSteps orderSteps;

    @BeforeEach
    public void setup() {
        orderSteps = new OrderSteps();
    }

    // Источник данных для теста
    public static Stream<Arguments> getColorVariants() {
        return Stream.of(
                Arguments.of(List.of("BLACK")),          // Один цвет
                Arguments.of(List.of("GREY")),           // Другой цвет
                Arguments.of(List.of("BLACK", "GREY")),  // Оба цвета
                Arguments.of(List.of())                  // Без цвета
        );
    }

    @ParameterizedTest
    @MethodSource("getColorVariants")
    @DisplayName("Создание заказа с различными вариантами цветов")
    public void checkOrderCreation(List<String> colors) {
        Response response = orderSteps.createOrder(colors);

        response.then()
                .statusCode(201)
                .body("track", notNullValue());
    }
}