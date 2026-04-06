package main.najah.test;

import main.najah.code.Recipe;
import main.najah.code.RecipeBook;
import main.najah.code.RecipeException;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

@Execution(ExecutionMode.CONCURRENT)
@DisplayName("Tests for RecipeBook Class")
public class TestRecipeBook {

    private RecipeBook recipeBook;
    private Recipe mocha;
    private Recipe latte;


    @BeforeEach
    @DisplayName("Setup before each testing")
    void setUp() throws RecipeException {
        recipeBook = new RecipeBook();

        mocha = new Recipe();
        mocha.setName("Mocha");
        mocha.setPrice("50");
        mocha.setAmtCoffee("2");

        latte = new Recipe();
        latte.setName("Latte");
        latte.setPrice("40");

        System.out.println("Individual test setup: recipes initialized");
    }

    @AfterEach
    @DisplayName("Setup after each testing")
    void tearDown() {
        System.out.println("Individual test cleanup: finished");
        recipeBook = null;
    }

    @Test
    @DisplayName("Adding a valid recipe should return true and store it")
    void testAddRecipeValid() {
        // Multiple assertions: checking boolean result and array content
        assertAll("Verify recipe addition",
                () -> assertTrue(recipeBook.addRecipe(mocha),"Should return true when adding a new recipe"),
                () -> assertEquals(mocha, recipeBook.getRecipes()[0], "First slot should contain mocha")
        );
    }

    @Test
    @DisplayName("Adding a duplicate recipe should return false")
    void testAddDuplicateRecipe() {
        recipeBook.addRecipe(mocha);
        boolean addedAgain = recipeBook.addRecipe(mocha);

        assertFalse(addedAgain, "Should not be able to add the same recipe twice");
    }



    @ParameterizedTest
    @ValueSource(ints = {0, 1, 2, 3})
    @DisplayName("Deleting recipes at various populated indices")
    void testDeleteRecipeValid(int index) {
        for (int i = 0; i < 4; i++) {
            Recipe r = new Recipe();
            r.setName("Coffee " + i);
            recipeBook.addRecipe(r);
        }
        String deletedName = recipeBook.deleteRecipe(index);
        assertEquals("Coffee " + index, deletedName, "Should return the name of the recipe at index " + index);
    }

    @Test
    @DisplayName("Deleting from an empty slot should return null")
    void testDeleteEmptyRecipeSlot() {
        assertNull(recipeBook.deleteRecipe(0), "Should return null when no recipe exists at the index");
    }

    @Test
    @DisplayName("Editing a recipe should update the book and return the old name")
    void testEditRecipeValid() {
        recipeBook.addRecipe(mocha);
        String oldName = recipeBook.editRecipe(0, latte);

        assertAll("Verify edit logic",
                () -> assertEquals("Mocha", oldName),
                () -> assertEquals(latte, recipeBook.getRecipes()[0])
        );
    }

    @Test
    @DisplayName("Editing a recipe should return null because there is not recipe in this index")
    void testEditRecipeInValid() {
       assertNull(recipeBook.editRecipe(0, latte));
    }

    @Test
    @DisplayName("Recipe internal validation - should throw exception for invalid price")
    void testRecipeException() {
        Recipe badRecipe = new Recipe();
        assertThrows(RecipeException.class, () -> {badRecipe.setPrice("-10");}, "Price must be a positive integer");
    }

    @Test
    @DisplayName("Ensure recipe array retrieval is efficient")
    void testGetRecipesTimeout() {
        assertTimeout(Duration.ofMillis(10), () -> {recipeBook.getRecipes();});
    }




    @Test
    @Disabled("Fixed by checking if the recipe exists before adding")
    @DisplayName("Intentionally failing test - Check capacity overflow")
    void testCapacityOverflow() {
        for(int i = 0; i < 10; i++) {
            Recipe r = new Recipe();
            r.setName("Coffee " + i);
            recipeBook.addRecipe(r);
        }
        // Since NUM_RECIPES is 4, adding the 5th should return false.
        assertTrue(recipeBook.addRecipe(new Recipe()), "This was expected to fail on overflow");
    }

    @Test
    @DisplayName("Adding a recipe when the book is full should return false")
    void testAddRecipeWhenFull() {
        for (int i = 0; i < 4; i++) {
            Recipe r = new Recipe();
            r.setName("Coffee " + i);
            recipeBook.addRecipe(r);
        }

        Recipe extra = new Recipe();
        extra.setName("Extra");

        assertFalse(recipeBook.addRecipe(extra),
                "Should return false when trying to add to a full recipe book");
    }


    @Test
    @DisplayName("Deleting the same index twice should not return null the second time")
    void testDeleteSameIndexTwice() {
        recipeBook.addRecipe(mocha);

        recipeBook.deleteRecipe(0);
        String result = recipeBook.deleteRecipe(0);

        assertNotNull(result,
                "Second delete should not return null because slot is not null anymore");
    }


    @Test
    @DisplayName("Editing with null recipe should throw NullPointerException")
    void testEditRecipeWithNull() {
        recipeBook.addRecipe(mocha);

        assertThrows(NullPointerException.class, () -> {
            recipeBook.editRecipe(0, null);
        });
    }


    @Test
    @DisplayName("Adding recipe should stop early when empty slot is found")
    void testAddStopsAtFirstEmptySlot() {
        recipeBook.addRecipe(mocha);

        Recipe r2 = new Recipe();
        r2.setName("Latte");

        recipeBook.addRecipe(r2);

        assertEquals(r2, recipeBook.getRecipes()[1]);
    }


    @Test
    @DisplayName("Adding recipe should fail after scanning full array with no space")
    void testAddScansFullArrayWithoutAdding() {
        for (int i = 0; i < 4; i++) {
            Recipe r = new Recipe();
            r.setName("Coffee " + i);
            recipeBook.addRecipe(r);
        }

        Recipe r5 = new Recipe();
        r5.setName("NoSpace");

        boolean result = recipeBook.addRecipe(r5);

        assertFalse(result);
    }

}

