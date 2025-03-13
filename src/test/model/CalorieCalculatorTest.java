package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalorieCalculatorTest {

    CalorieCalculator tcc;
    MealOfTheDay breakfast;
    MealOfTheDay lunch;
    MealOfTheDay dinner;
    MealOfTheDay snacks;
    FoodCollection collection;
    Food food;

    @BeforeEach
    public void setUp() {
        tcc = new CalorieCalculator("a");
    }

    @Test
    public void testConstructor() {
        assertEquals("a", tcc.getName());
        assertEquals(null, tcc.getUser());
        breakfast = tcc.getBreakfast();
        lunch = tcc.getLunch();
        dinner = tcc.getDinner();
        snacks = tcc.getSnacks();
        collection = tcc.getFoodCollection();
        assertTrue(breakfast.isMealEmpty());
        assertTrue(lunch.isMealEmpty());
        assertTrue(dinner.isMealEmpty());
        assertTrue(snacks.isMealEmpty());
        assertTrue(collection.isFoodCollectionEmpty());
    }

    @Test
    public void testRegister() {
        tcc.register("Kristen");
        User user = tcc.getUser();
        assertEquals("Kristen", user.getName());
        assertEquals(0, user.getAge());
        assertEquals(0, user.getHeight());
        assertEquals(0, user.getWeight());

    }

    @Test
    public void testUpdateUserInfo() {
        tcc.register("Kristen");
        tcc.updateUserInfo(168, 50, 21);
        User user = tcc.getUser();
        assertEquals(168, user.getHeight());
        assertEquals(50, user.getWeight());
        assertEquals(21, user.getAge());
    }

    @Test
    public void testMakeNewFood() {
        food = tcc.makeNewFood("apple", 100, "fruit");
        assertEquals("apple", food.getName());
        assertEquals(100, food.getMass());
        assertEquals("fruit", food.getCategory());
        assertEquals(0, food.getCalorie());
        assertEquals(0, food.getCarbohydrate());
        assertEquals(0, food.getFat());
        assertEquals(0, food.getProtein());
    }

    @Test
    public void testAddNutritionInfo() {
        food = tcc.makeNewFood("apple", 100, "fruit");
        tcc.addNutritionInfo(food, 1, 1, 1, 1);
        assertEquals(1, food.getCalorie());
        assertEquals(1, food.getCarbohydrate());
        assertEquals(1, food.getFat());
        assertEquals(1, food.getProtein());
    }

    @Test
    public void testAddFoodTo() {
        food = tcc.makeNewFood("apple", 100, "fruit");
        tcc.addFoodTo(food, "breakfast");
        tcc.addFoodTo(food, "lunch");
        tcc.addFoodTo(food, "dinner");
        tcc.addFoodTo(food, "snacks");
        breakfast = tcc.getBreakfast();
        lunch = tcc.getLunch();
        dinner = tcc.getDinner();
        snacks = tcc.getSnacks();
        collection = tcc.getFoodCollection();
        assertFalse(collection.isFoodCollectionEmpty());
        assertFalse(breakfast.isMealEmpty());
        assertFalse(lunch.isMealEmpty());
        assertFalse(dinner.isMealEmpty());
        assertFalse(snacks.isMealEmpty());
    }

    @Test
    public void testAddFoodToCollection() {
        food = tcc.makeNewFood("apple", 100, "fruit");
        tcc.addFoodToCollection(food);
        collection = tcc.getFoodCollection();
        assertFalse(collection.isFoodCollectionEmpty());
    }

    @Test
    public void testRemoveFoodByNameFrom() {
        food = tcc.makeNewFood("apple", 100, "fruit");
        tcc.addFoodTo(food, "breakfast");
        tcc.addFoodTo(food, "lunch");
        tcc.addFoodTo(food, "dinner");
        tcc.addFoodTo(food, "snacks");
        assertTrue(tcc.removeFoodByNameFrom("apple", "breakfast"));
        assertTrue(tcc.removeFoodByNameFrom("apple", "lunch"));
        assertTrue(tcc.removeFoodByNameFrom("apple", "dinner"));
        assertTrue(tcc.removeFoodByNameFrom("apple", "snacks"));
        breakfast = tcc.getBreakfast();
        lunch = tcc.getLunch();
        dinner = tcc.getDinner();
        snacks = tcc.getSnacks();
        assertTrue(breakfast.isMealEmpty());
        assertTrue(lunch.isMealEmpty());
        assertTrue(dinner.isMealEmpty());
        assertTrue(snacks.isMealEmpty());
    }

    @Test
    public void testRemoveFoodFrom() {
        food = tcc.makeNewFood("banana", 200, "fruit");
        tcc.addFoodTo(food, "breakfast");
        tcc.addFoodTo(food, "lunch");
        tcc.addFoodTo(food, "dinner");
        tcc.addFoodTo(food, "snacks");
        assertTrue(tcc.removeFoodFrom(food, "breakfast"));
        assertTrue(tcc.removeFoodFrom(food, "lunch"));
        assertTrue(tcc.removeFoodFrom(food, "dinner"));
        assertTrue(tcc.removeFoodFrom(food, "snacks"));
        breakfast = tcc.getBreakfast();
        lunch = tcc.getLunch();
        dinner = tcc.getDinner();
        snacks = tcc.getSnacks();
        assertTrue(breakfast.isMealEmpty());
        assertTrue(lunch.isMealEmpty());
        assertTrue(dinner.isMealEmpty());
        assertTrue(snacks.isMealEmpty());
    }

    @Test
    public void testGetMeal() {
        assertEquals(tcc.getBreakfast(), tcc.getMeal("breakfast"));
        assertEquals(tcc.getLunch(), tcc.getMeal("lunch"));
        assertEquals(tcc.getDinner(), tcc.getMeal("dinner"));
        assertEquals(tcc.getSnacks(), tcc.getMeal("snacks"));
    }

}
