import io.qameta.allure.Step;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class UserApi {

    private static final String BASE_URL = "https://stellarburgers.education-services.ru";
    private static final String REGISTER_PATH = "/api/auth/register";
    private static final String LOGIN_PATH = "/api/auth/login";
    private static final String USER_PATH = "/api/auth/user";

    @Step("Создание пользователя через API: {user.email}")
    public String createUser(UserData user) {
        Response response = given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post(REGISTER_PATH);

        response.then().statusCode(200);
        return response.jsonPath().getString("accessToken");
    }

    @Step("Получение токена пользователя через API: {user.email}")
    public String getAccessToken(UserData user) {
        return given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post(LOGIN_PATH)
                .then()
                .extract()
                .path("accessToken");
    }

    @Step("Удаление пользователя через API")
    public void deleteUser(String accessToken) {
        if (accessToken == null) {
            return;
        }
        given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .header("Authorization", accessToken)
                .when()
                .delete(USER_PATH);
    }
}
