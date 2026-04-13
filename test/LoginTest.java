import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class LoginTest {

    private Login login = new Login("kyl_1", "Ch&&sec@ke99!", "Kyle","Mbawu");

    @Test
    void testLoginSuccessful() {
        boolean actual = login.login("kyl_1", "Ch&&sec@ke99!");
        assertTrue(actual, "Login should succeed with correct credentials");
        assertEquals("Login Successful", login.returnStatus(actual));
    }

    @Test
    void testLoginFailed() {
        boolean actual = login.login("wrongUser", "wrongPass");
        assertFalse(actual, "Login should fail with incorrect credentials");
        assertEquals("Login failed", login.returnStatus(actual));
    }
}
