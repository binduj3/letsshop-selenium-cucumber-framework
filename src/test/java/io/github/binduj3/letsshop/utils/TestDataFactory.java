package io.github.binduj3.letsshop.utils;

import io.github.binduj3.letsshop.models.RegistrationData;
import io.github.binduj3.letsshop.models.UserTestData;
import net.datafaker.Faker;

import java.util.UUID;

public class TestDataFactory {
    private static final Faker FAKER = new Faker();

    public static String uniqueEmail(RegistrationData user) {
        String name = (user.firstName() + "." + user.lastName()).toLowerCase().replaceAll("[^a-z.]", "");
        return name + "." + UUID.randomUUID().toString().substring(0, 8) + TestDataReader.Users.emailDomain();
    }

    public static RegistrationData newUser()
    {
        return new RegistrationData(FAKER.name().firstName(),
                FAKER.name().lastName(),
                String.valueOf(FAKER.number().numberBetween(6_000_000_000L, 9_999_999_999L)),
                FAKER.selection().oneOf("Doctor", "Student", "Engineer","Scientist"),
                FAKER.selection().oneOf("Male", "Female"),
                FAKER.credentials().password(8, 16, true, true));
    }
}
