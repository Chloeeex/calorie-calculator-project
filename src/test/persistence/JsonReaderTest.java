package persistence;

import static org.junit.Assert.fail;

import java.io.IOException;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import model.CalorieCalculator;
import model.Food;

public class JsonReaderTest {

    @Test
    public void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/nonExistentFile.json");
        try {
            CalorieCalculator cc = reader.read();
            fail("IOException should have been thrown");
        } catch (IOException e) {
            System.out.println("pass!");
        }
    }

    @Test
    public void testReaderCalorieCalculatorHasNothing() {
        JsonReader reader = new JsonReader("./data/testReaderCalorieCalculatorHasNothing.json");
        try {
            CalorieCalculator cc = reader.read();
            assertEquals("a", cc.getName());
            assertEquals(null, cc.getUser());
            assertTrue(cc.getBreakfast().isMealEmpty());
            assertTrue(cc.getLunch().isMealEmpty());
            assertTrue(cc.getDinner().isMealEmpty());
            assertTrue(cc.getSnacks().isMealEmpty());
            assertTrue(cc.getFoodCollection().isFoodCollectionEmpty());
        } catch (IOException e) {
            fail("could not read from file");
        }
    }

    @Test
    public void testReaderCalorieCalculatorGeneral() {
        JsonReader reader = new JsonReader("./data/testReaderCalorieCalculatorGeneral.json");
        try {
            CalorieCalculator rc = reader.read();
            CalorieCalculator cc = new CalorieCalculator("a");
            cc.register("Kristen");
            cc.updateUserInfo(168, 55, 21);
            Food apple = cc.makeNewFood("apple", 100, "fruit");
            cc.addNutritionInfo(apple, 0.2, 0.2, 3.2, 40);
            cc.addFoodTo(apple, "breakfast");

            Food chicken = cc.makeNewFood("chicken", 100, "whiteMeat");
            cc.addNutritionInfo(chicken, 20, 20, 5, 150);
            cc.addFoodTo(chicken, "lunch");

            Food rice = cc.makeNewFood("rice", 100, "grain");
            cc.addNutritionInfo(rice, 5, 8, 80, 200);
            cc.addFoodTo(rice, "lunch");

            Food pepper = cc.makeNewFood("pepper", 100, "vegetable");
            cc.addNutritionInfo(pepper, 0.1, 0.5, 2.1, 30);
            cc.addFoodTo(pepper, "dinner");

            Food beef = cc.makeNewFood("beef", 100, "redMeat");
            cc.addNutritionInfo(beef, 30, 30, 5, 180);
            cc.addFoodTo(beef, "dinner");

            Food banana = cc.makeNewFood("banana", 100, "fruit");
            cc.addNutritionInfo(banana, 0.3, 0.5, 4.0, 60);
            cc.addFoodTo(banana, "snacks");

            assertEquals("a", rc.getName());
            assertTrue(rc.getUser().compareUsers(cc.getUser()));
            assertTrue(rc.getBreakfast().compareMeals(cc.getBreakfast()));
            assertTrue(rc.getLunch().compareMeals(cc.getLunch()));
            assertTrue(rc.getDinner().compareMeals(cc.getDinner()));
            assertTrue(rc.getSnacks().compareMeals(cc.getSnacks()));
            assertTrue(rc.getFoodCollection().compareCollections(cc.getFoodCollection()));
        } catch (IOException e) {
            fail("could not read from file");
        }
    }
}
