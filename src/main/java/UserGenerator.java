import java.util.UUID;

public class UserGenerator {

    private UserGenerator() {
    }

    // Уникальный пользователь
    public static UserData random() {
        String unique = UUID.randomUUID().toString().substring(0, 8);
        return new UserData(
                "TestUser" + unique,
                "test_" + unique + "@yandex.ru",
                "password" + unique
        );
    }

    // Пользователь с паролем короче шести символов — для негативной проверки
    public static UserData withShortPassword() {
        String unique = UUID.randomUUID().toString().substring(0, 8);
        return new UserData(
                "TestUser" + unique,
                "test_" + unique + "@yandex.ru",
                "12345"
        );
    }
}
