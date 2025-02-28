package persistence;

import static org.junit.Assert.fail;

import java.io.IOException;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import model.CalorieCalculator;
import model.Food;
import model.FoodCollection;
import model.MealOfTheDay;

public class JsonWriterTest {

    @Test
    public void testWriterFileNotFound() {
        try {
            CalorieCalculator cc = new CalorieCalculator("a");
            JsonWriter writer = new JsonWriter("./data\testNonExistingFile.json");
            writer.open();
            fail("exception should have been thrown");
        } catch (IOException e) {
            System.out.println("pass");
        }
    }

    @Test
    public void testWriterCalorieCalculatorHasNothing() {
        try {
            CalorieCalculator cc = new CalorieCalculator("a");
            JsonWriter writer = new JsonWriter("./data/testWriterCalorieCalculatorHasNothing.json");
            writer.open();
            writer.write(cc);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterCalorieCalculatorHasNothing.json");
            cc = reader.read();
            assertEquals("a", cc.getName());
            assertEquals(null, cc.getUser());
            MealOfTheDay breakfast = cc.getBreakfast();
            MealOfTheDay lunch = cc.getLunch();
            MealOfTheDay dinner = cc.getDinner();
            MealOfTheDay snacks = cc.getSnacks();
            FoodCollection collection = cc.getFoodCollection();
            assertTrue(breakfast.isMealEmpty());
            assertTrue(lunch.isMealEmpty());
            assertTrue(dinner.isMealEmpty());
            assertTrue(snacks.isMealEmpty());
            assertTrue(collection.isFoodCollectionEmpty());
        } catch (IOException e) {
            fail("no exception should have been thrown");
        }
    }

    @Test
    public void testWriterCalorieCalculatorGeneral() {
        try {
            CalorieCalculator cc = new CalorieCalculator("a");
            cc.register("Kristen");
            cc.updateUserInfo(168, 50, 21);
            Food pear = cc.makeNewFood("pear", 100, "fruit");
            cc.addNutritionInfo(pear, 1, 1, 1, 1);
            cc.addFoodTo(pear, "lunch");
            Food pumpkin = cc.makeNewFood("pumpkin", 100, "vegetable");
            cc.addFoodTo(pumpkin, "dinner");
            Food bread = cc.makeNewFood("bread", 100, "grain");
            cc.addFoodTo(bread, "grain");
            Food fish = cc.makeNewFood("fish", 100, "whiteMeat");
            cc.addFoodTo(fish, "snacks");
            JsonWriter writer = new JsonWriter("./data/testWriterCalorieCalculatorGeneral.json");
            writer.open();
            writer.write(cc);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterCalorieCalculatorGeneral.json");
            CalorieCalculator rc = reader.read();
            assertEquals("a", rc.getName());
            rc.getUser().compareUsers(cc.getUser());
            rc.getFoodCollection().compareCollections(cc.getFoodCollection());
            rc.getBreakfast().compareMeals(cc.getBreakfast());
            rc.getLunch().compareMeals(cc.getLunch());
            rc.getDinner().compareMeals(cc.getDinner());
            rc.getSnacks().compareMeals(cc.getSnacks());
        } catch (IOException e) {
            fail("no exception should have been thrown");
        }
    }

}