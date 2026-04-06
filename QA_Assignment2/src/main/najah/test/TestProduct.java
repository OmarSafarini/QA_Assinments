package main.najah.test;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;

import main.najah.code.Calculator;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import main.najah.code.Product;

import static org.junit.jupiter.api.Assertions.*;

@Execution(ExecutionMode.CONCURRENT)
@DisplayName("Tests for Product Class")
public class TestProduct {
    Product p;

    @BeforeAll
    @DisplayName("Setup before all testing")
    static void setupAll() {
        System.out.println("Before all test cases : setup complete");
    }

    @AfterAll
    @DisplayName("Setup after all testing")
    static void tearDownAll() {
        System.out.println("All Product tests finished: cleanup complete");
    }

    @BeforeEach
    @DisplayName("Setup before each testing")
    void setup() {
        p = new Product("Laptop", 1000.0);
        System.out.println("Before each test: product initialized");
    }

    @AfterEach
    @DisplayName("Setup after each testing")
    void tearDown() {
        System.out.println("After each test: cleaning up");
    }


    @Test
    @DisplayName("Constructor should set name and price correctly")
    void testConstructorValid() {
        assertAll("Verify constructor fields",
                () -> assertEquals("Laptop", p.getName()),
                () -> assertEquals(1000.0, p.getPrice())
        );
    }

    @Test
    @DisplayName("Constructor should throw exception for negative price")
    void testConstructorInvalid() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            new Product("MacBook", -10.0);
        });
        assertEquals("Price must be non-negative", exception.getMessage());
    }

    @Test
    @DisplayName("Discount calculation within valid range (0-50%)")
    void testApplyDiscountValid() {
        p.applyDiscount(20.0);
        assertAll("Verify discount and final price",
                () -> assertEquals(20.0, p.getDiscount()),
                () -> assertEquals(800.0, p.getFinalPrice())
        );
    }

    @ParameterizedTest
    @ValueSource(doubles = {-5.0, 50.1, 100.0})
    @DisplayName("Discount should throw exception for values outside [0, 50]")
    void testApplyDiscountInvalid(double invalidDiscount) {
        assertThrows(IllegalArgumentException.class, () -> {
            p.applyDiscount(invalidDiscount);
        });
    }

    @Test
    @DisplayName("Ensure final price calculation is fast")
    void testGetFinalPriceTimeout() {
        assertTimeout(Duration.ofMillis(100), () -> {
            p.getFinalPrice();
        });
    }

    @Test
    @Disabled("Fixed by adjusting the expected value to 900.0 instead of 500.0")
    @DisplayName("Intentionally failing test - Incorrect math")
    void testFailingDiscount() {
        p.applyDiscount(10.0);
        assertEquals(500.0, p.getFinalPrice(), "Math error in expectation");
    }



}
