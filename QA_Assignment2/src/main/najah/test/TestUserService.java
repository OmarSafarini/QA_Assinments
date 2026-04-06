package main.najah.test;

import main.najah.code.UserService;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@Execution(ExecutionMode.CONCURRENT)
@DisplayName("Tests for UserService Class")
public class TestUserService {

    private UserService userService;

    @BeforeEach
    @DisplayName("Setup before each testing")
    void setUp() {
        userService = new UserService();
    }

    @Test
    @DisplayName("Email validation should pass for correct formats")
    void testIsValidEmailValid() {
        assertTrue(userService.isValidEmail("student@najah.edu"), "Email containing '@' and '.' should be valid");
    }

    @ParameterizedTest
    @ValueSource(strings = {"userexample.com", "user@example", "userexample", ""})
    @DisplayName("Email validation should fail for formats missing @ or .")
    void testIsValidEmailInvalid(String invalidEmail) {
        assertFalse(userService.isValidEmail(invalidEmail), "Email missing required characters should be invalid");
    }

    @Test
    @DisplayName("Email validation should handle null values safely")
    void testIsValidEmailNull() {
        assertFalse(userService.isValidEmail(null), "Null email should return false");
    }

    @Test
    @DisplayName("Authentication should succeed for correct credentials")
    void testAuthenticateValid() {
        assertTrue(userService.authenticate("admin", "1234"), "Valid username and password should authenticate");
    }

    @Test
    @DisplayName("Authentication should fail for incorrect credentials")
    void testAuthenticateInvalid() {
        assertAll("Verify multiple invalid login combinations",
                () -> assertFalse(userService.authenticate("admin", "wrongpass"), "Correct user, wrong password should fail"),
                () -> assertFalse(userService.authenticate("wronguser", "1234"), "Wrong user, correct password should fail"),
                () -> assertFalse(userService.authenticate("wronguser", "wrongpass"), "Completely wrong credentials should fail"),
                () -> assertFalse(userService.authenticate(null, null), "Null credentials should fail")
        );
    }

    @Test
    @DisplayName("Authentication process should be fast (Timeout Test)")
    void testAuthenticateTimeout() {
        assertTimeout(Duration.ofMillis(50), () -> {
            userService.authenticate("admin", "1234");
        }, "Authentication took longer than 50 milliseconds");
    }

    @Test
    @DisplayName("Demonstrate assertThrows capability")
    void testAssertThrowsRequirement() {
        assertThrows(NullPointerException.class, () -> {
            UserService nullService = null;
            nullService.isValidEmail("test@test.com");
        }, "Should throw NullPointerException when called on a null object");
    }
}