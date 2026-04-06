package main.najah.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

import main.najah.code.Calculator;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.Duration;

@Execution(ExecutionMode.CONCURRENT)
@DisplayName("Calculator Tests")
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class TestCalculator {

    private Calculator calculator;

    @BeforeAll
    @DisplayName("Setup before all testing")
    static void setupAll() {
        System.out.println("Before all test cases : setup complete.");
    }

    @AfterAll
    @DisplayName("Setup after all testing")
    static void tearDownAll() {
        System.out.println("After all test cases : teardown complete");
    }

    @BeforeEach
    @DisplayName("Setup before each testing")
    void setup() {
        System.out.println("Before each method : Instantiating Calculator");
        calculator = new Calculator();
    }

    @AfterEach
    @DisplayName("Setup after each testing")
    void tearDown() {
        System.out.println("After each method : Cleaning up the object after test");
        calculator = null;
    }

    @Order(1)
    @DisplayName("Testing the add method with multiple valid inputs")
    @ParameterizedTest
    @CsvSource({
            "1, 2, 3",
            "10, 20, 30",
            "-5, 5, 0",
            "-5, -5, -10",
            "0, 0, 0"
    })
    void testAdd(int a, int b, int expected) {
        assertEquals(expected, calculator.add(a, b), "The addition result should match the expected value");
    }

    @Order(2)
    @DisplayName("Testing the divide method for valid and invalid input")
    @Test
    void testDivide() {
        assertEquals(2, calculator.divide(10, 5), "10 / 5 should equal 2");
        // Invalid input
        Exception exception = assertThrows(ArithmeticException.class, () -> calculator.divide(10, 0));
        assertEquals("Cannot divide by zero", exception.getMessage(), "Exception message should match.");
    }

    @Order(3)
    @DisplayName("Testing the factorial method with valid inputs under timeout")
    @Test
    void testFactorialWithTimeout() {
        assertTimeoutPreemptively(Duration.ofSeconds(1), () -> {
            assertEquals(120, calculator.factorial(5), "Factorial of 5 should be 120");
        });
    }

    @Order(4)
    @DisplayName("Testing the factorial method with invalid negative input")
    @Test
    void testFactorialInvalid() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-5), "Negative input should throw IllegalArgumentException");
    }

    @Order(5)
    @DisplayName("Intentionally Failing Test")
    @Disabled("This test fails intentionally. To fix it, change the expected value from 5 to 4.")
    @Test
    void testIntentionallyFailing() {
        assertEquals(5, calculator.add(2, 2), "2 + 2 should be 4, but we expect 5 to cause a failure");
    }

}
