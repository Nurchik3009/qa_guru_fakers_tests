package testdata;

import com.github.javafaker.Faker;

import java.util.Locale;

public class TestData {

    private final Faker faker = new Faker();
    private final Faker fakerRu = new Faker(new Locale("ru"));

    // Данные для TextBoxTests
    public String userName = fakerRu.name().fullName();
    public String userEmail = faker.internet().emailAddress();
    public String currentAddress = fakerRu.address().fullAddress();
    public String permanentAddress = fakerRu.address().fullAddress();

    // Данные для StudentRegistrationFormTest
    public String name = fakerRu.name().firstName();
    public String surname = fakerRu.name().lastName();
    public String email = faker.internet().emailAddress();
    public String gender = faker.options().option("Female", "Male", "Other");
    public String phoneNumber = faker.phoneNumber().subscriberNumber(10);
    public String dayOfBirth = String.valueOf(faker.number().numberBetween(1, 28));
    public String monthOfBirth = faker.options().option(
            "January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"
    );
    public String yearOfBirth = String.valueOf(faker.number().numberBetween(1980, 2000));
    public String subjects = faker.options().option(
            "Maths", "Chemistry", "English", "Computer Science", "Commerce"
    );
    public String hobbies = faker.options().option("Sports", "Reading", "Music");
    public String imgText = "QA.jpg";
    public String address = fakerRu.address().fullAddress();

    public String state = faker.options().option("NCR", "Uttar Pradesh", "Haryana", "Rajasthan");

    public String city = generateCity(state);

    public String successfulMessage = "Thanks for submitting the form";

    // Вспомогательный метод для связки Штат - Город
    private String generateCity(String state) {
        switch (state) {
            case "NCR":
                return faker.options().option("Delhi", "Gurgaon", "Noida");
            case "Uttar Pradesh":
                return faker.options().option("Agra", "Lucknow", "Merrut");
            case "Haryana":
                return faker.options().option("Karnal", "Panipat");
            case "Rajasthan":
                return faker.options().option("Jaipur", "Jaiselmer");
            default:
                return "";
        }
    }

    // Негативные данные
    public String invalidEmail = "invalidEmail";
    public String invalidPhone = "12345";
}