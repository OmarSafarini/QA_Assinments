package main.najah.test;

import main.najah.code.Recipe;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@Execution(ExecutionMode.CONCURRENT)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@DisplayName("Recipe Class Test Suite")
public class RecipeTest {

    private Recipe recipe;

    @BeforeEach
    @DisplayName("Setup before each testing")
    void setup() {
        System.out.println("BeforeEach: Setting up a fresh Recipe instance.");
        recipe = new Recipe();
    }


    @Test
    @Order(1)
    @DisplayName("Test setting valid positive integers for Chocolate")
    void testSetAmtChocolateValid() throws Exception { // Assuming RecipeException extends Exception
        recipe.setAmtChocolate("5");
        assertEquals(5, recipe.getAmtChocolate(), "Amount of chocolate should be exactly 5");
    }

    @Test
    @Order(2)
    @DisplayName("Test setting invalid negative integers for Chocolate throws RecipeException")
    void testSetAmtChocolateInvalidNegative() {
        Exception exception = assertThrows(Exception.class, () -> {
            recipe.setAmtChocolate("-3");
        });
        assertEquals("Units of chocolate must be a positive integer", exception.getMessage());
    }

    @Test
    @Order(3)
    @DisplayName("Test setting invalid strings for Coffee throws RecipeException")
    void testSetAmtCoffeeInvalidString() {
        assertThrows(Exception.class, () -> {
            recipe.setAmtCoffee("abc");
        }, "Should throw an exception when passing letters instead of numbers");
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "1", "10", "100"})
    @Order(4)
    @DisplayName("Parameterized Test: Setting various valid amounts for Milk")
    void testSetAmtMilkParameterized(String milkAmount) throws Exception {
        recipe.setAmtMilk(milkAmount);
        assertEquals(Integer.parseInt(milkAmount), recipe.getAmtMilk());
    }

    @Test
    @Order(5)
    @DisplayName("Test setting and getting Name")
    void testSetNameAndGetName() {
        recipe.setName("Mocha");
        assertEquals("Mocha", recipe.getName());
        assertEquals("Mocha", recipe.toString(), "toString should return the name of the recipe");
    }

    @Test
    @Order(6)
    @DisplayName("Test setting valid Price")
    void testSetPriceValid() throws Exception {
        recipe.setPrice("50");
        assertEquals(50, recipe.getPrice());
    }

    @Test
    @Order(7)
    @DisplayName("Test Equals and HashCode")
    void testEqualsAndHashCode() {
        Recipe recipe2 = new Recipe();
        recipe.setName("Latte");
        recipe2.setName("Latte");

        assertTrue(recipe.equals(recipe2));
        assertEquals(recipe.hashCode(), recipe2.hashCode());

        recipe2.setName("Espresso");
        assertFalse(recipe.equals(recipe2));
    }

    @Test
    @Order(8)
    @Timeout(value = 1)
    @DisplayName("Timeout Test: Object creation should be fast")
    void testCreationTimeout() {
        assertTimeoutPreemptively(Duration.ofMillis(500), () -> {
            Recipe fastRecipe = new Recipe();
            fastRecipe.setName("Quick Brew");
            assertNotNull(fastRecipe);
        });
    }

    @Test
    @Order(9)
    @Disabled("Intentionally failing test. Fix by changing expected value from 999 to 0")
    @DisplayName("Disabled Test: Intentionally failing default price check")
    void testDefaultPriceFailing() {
        assertEquals(999, recipe.getPrice(), "This will fail because default is 0");
    }

    @Test
    @Order(10)
    @DisplayName("Test setting and getting valid Sugar amount")
    void testSetAndGetAmtSugarValid() throws Exception {
        recipe.setAmtSugar("10");
        assertEquals(10, recipe.getAmtSugar(), "Amount of sugar should be exactly 10");
    }

    @Test
    @Order(11)
    @DisplayName("Test setting invalid negative Sugar amount throws exception")
    void testSetAmtSugarInvalidNegative() {
        Exception exception = assertThrows(Exception.class, () -> {
            recipe.setAmtSugar("-5");
        });
        assertEquals("Units of sugar must be a positive integer", exception.getMessage());
    }

    @Test
    @Order(12)
    @DisplayName("Test setting invalid string for Sugar throws exception")
    void testSetAmtSugarInvalidString() {
        Exception exception = assertThrows(Exception.class, () -> {
            recipe.setAmtSugar("sweet");
        });
        assertEquals("Units of sugar must be a positive integer", exception.getMessage());
    }

    @Test
    @Order(13)
    @DisplayName("Test setting and getting valid Coffee amount")
    void testSetAndGetAmtCoffeeValid() throws Exception {
        recipe.setAmtCoffee("8");
        assertEquals(8, recipe.getAmtCoffee(), "Amount of coffee should be exactly 8");
    }

}