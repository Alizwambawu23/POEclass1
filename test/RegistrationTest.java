import org.junit.jupiter.api.Test;

import java.net.PasswordAuthentication;

import static org.junit.jupiter.api.Assertions.*;

class RegistrationTest {
    Registration registration = new Registration();

    // Testing Username
    @Test
    void testUsernameTrue() {
        assertTrue(registration.isValidUsername("kyl_1"),
                "Username has been successfully captured");
    }

    @Test
    void testUsernameFalse() {
        assertFalse(registration.isValidUsername("kyle"),
                "Username is not correctly formatted. Please ensure your username contains an underscore and is more than five characters in length");
    }
    @Test
    void testPasswordTrue() {
        assertTrue(registration.isValidPassword("Ch&&sec@ke99!"),
                "Password successfully captured");
    }

    @Test
    void testisPasswordFalse() {
        assertFalse(registration.isValidPassword("password"),
                "Password is not correctly formatted. Please ensure your password contains at least eight characters, a capital letter, a number, and a special character");

    }

    // Testing Cell Phone Number
    @Test
    void testCellPhoneNumberTrue() {
        assertTrue(registration.isValidCellPhoneNumber("+27838968976"),
                "Cell phone number successfully added");
    }

    @Test
    void testCellPhoneNumberFalse() {
        assertFalse(registration.isValidCellPhoneNumber("08966553"),
                "Cell phone number incorrectly formatted or does not contain international code");
    }
}

