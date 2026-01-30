package utils;

import net.datafaker.Faker;

public class FakerUtils {
    private static final Faker faker = new Faker();

    public static String generateFirstName() {
        return faker.name().firstName();
    }

    public static String generateLastName() {
        return faker.name().lastName();
    }

    public static String generateUsername() {
        return faker.name().username();
    }

    public static String generatePassword() {
        return faker.internet().password(8, 16, true, true); // Długość 8-16, litery, cyfry
    }

    public static String generateEmail() {
        return faker.internet().emailAddress();
    }

    public static String generateJobTitle() {
        return faker.job().title();
    }
}