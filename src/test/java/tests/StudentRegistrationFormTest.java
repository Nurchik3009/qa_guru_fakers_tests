package tests;

import org.junit.jupiter.api.Test;
import testdata.TestData;

import static testdata.TestData.*;

public class StudentRegistrationFormTest extends TestBase {

    @Test
    void successfulFillFormTest() {

        TestData data = new TestData();

        registrationPage
                .openPage()
                .removeBanners()
                .typeFirstName(data.name)
                .typeLastName(data.surname)
                .typeEmail(data.email)
                .setGender(data.gender)
                .typePhoneNumber(data.phoneNumber)
                .setDateOfBirth(data.dayOfBirth, data.monthOfBirth, data.yearOfBirth)
                .typeSubject(data.subjects)
                .setHobby(data.hobbies)
                .uploadPicture(data.imgText)
                .typeCurrentAddress(data.address)
                .setStateAndCity(data.state, data.city)
                .submit()
                .checkRegistrationResult()
                .checkResult("Student Name", data.name + " " + data.surname)
                .checkResult("Student Email", data.email)
                .checkResult("Gender", data.gender)
                .checkResult("Mobile", data.phoneNumber)
                .checkResult("Date of Birth",
                        data.dayOfBirth + " " + data.monthOfBirth + "," + data.yearOfBirth)
                .checkResult("Subjects", data.subjects)
                .checkResult("Hobbies", data.hobbies)
                .checkResult("Picture", data.imgText)
                .checkResult("Address", data.address)
                .checkResult("State and City", data.state + " " + data.city);
    }

    @Test
    void submitFormWithRequiredFieldsOnlyTest() {
        TestData data = new TestData();

        registrationPage
                .openPage()
                .removeBanners()
                .typeFirstName(data.name)
                .typeLastName(data.surname)
                .setGender(data.gender)
                .typePhoneNumber(data.phoneNumber)
                .submit()
                .checkRegistrationResult()
                .checkResult("Student Name", data.name + " " + data.surname)
                .checkResult("Gender", data.gender)
                .checkResult("Mobile", data.phoneNumber);
    }

    @Test
    void emptyFormNegativeTest() {
        TestData data = new TestData();

        registrationPage
                .openPage()
                .removeBanners()
                .submit();
    }

    @Test
    void missingFirstNameNegativeTest() {
        TestData data = new TestData();

        registrationPage
                .openPage()
                .removeBanners()
                .typeLastName(data.surname)
                .setGender(data.gender)
                .typePhoneNumber(data.phoneNumber)
                .submit();
    }

    @Test
    void missingGenderNegativeTest() {
        TestData data = new TestData();

        registrationPage
                .openPage()
                .removeBanners()
                .typeFirstName(data.name)
                .typeLastName(data.surname)
                .typePhoneNumber(data.phoneNumber)
                .submit();
    }

    @Test
    void invalidPhoneNumberNegativeTest() {
        TestData data = new TestData();

        registrationPage
                .openPage()
                .removeBanners()
                .typeFirstName(data.name)
                .typeLastName(data.surname)
                .setGender(data.gender)
                .typePhoneNumber(data.invalidPhone)
                .submit();
    }

    @Test
    void invalidEmailNegativeTest() {
        TestData data = new TestData();

        registrationPage
                .openPage()
                .removeBanners()
                .typeEmail(data.invalidEmail)
                .submit();
    }
}