package tests;

import org.junit.jupiter.api.Test;
import testdata.TestData;

public class TextBoxTests extends TestBase {

    @Test
    void successfulFillFormTest() {
        TestData data = new TestData();

        textBoxPage
                .openPage()
                .typeUserName(data.userName)
                .typeUserEmail(data.userEmail)
                .typeCurrentAddress(data.currentAddress)
                .typePermanentAddress(data.permanentAddress)
                .submitForm()
                .checkField("name", data.userName)
                .checkField("email", data.userEmail)
                .checkField("currentAddress", data.currentAddress)
                .checkField("permanentAddress", data.permanentAddress);
    }

    @Test
    void successfulFillFormWithoutAddressTest() {
        TestData data = new TestData();

        textBoxPage
                .openPage()
                .typeUserName(data.userName)
                .typeUserEmail(data.userEmail)
                .submitForm()
                .checkField("name", data.userName)
                .checkField("email", data.userEmail);
    }

    @Test
    void successfulFillFormWithoutAddressTest_chaining() {
        TestData data = new TestData();

        textBoxPage
                .openPage()
                .typeUserName(data.userName)
                .typeUserEmail(data.userEmail)
                .submitForm()
                .checkField("name", data.userName)
                .checkField("email", data.userEmail);
    }

    @Test
    void emptyFormTest() {
        TestData data = new TestData();

        textBoxPage
                .openPage()
                .submitForm();
    }
}