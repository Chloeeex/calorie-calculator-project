package model;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

public class MealOfTheDayTest {
    MealOfTheDay breakfast;
    List<Food> foodList;
    List<Food> foodListBefore;
    Food food1;
    Food food2;

    @BeforeEach
    public void setUp() {
        breakfast = new MealOfTheDay("Breakfast");
        food1 = new Food("apple", 200, "fruit");
        food2 = new Food("orange", 100, "fruit");
        food1.setCalorie(53);
        food2.setCalorie(47);

    }

    @Test
    public void testConstructor() {
        assertEquals("Breakfast", breakfast.getType());
        foodList = breakfast.getFoodList();
        assertTrue(foodList.isEmpty());

    }

    @Test
    public void testAddFoodNotIn() {
        breakfast.addFood(food1);
        foodList = breakfast.getFoodList();
        assertEquals(1, foodList.size());
        assertEquals(food1, foodList.get(0));

    }

    @Test
    public void testAddFoodAlreadyIn() {
        breakfast.addFood(food2);
        breakfast.addFood(food2);
        foodList = breakfast.getFoodList();
        assertEquals(1, foodList.size());
        assertEquals(food2, foodList.get(0));
    }

    @Test
    public void testRemoveFoodAlreadyIn() {
        breakfast.addFood(food1);
        breakfast.addFood(food2);
        breakfast.removeFood(food1);
        foodList = breakfast.getFoodList();
        assertEquals(1, foodList.size());
        assertEquals(food2, foodList.get(0));

    }

    @Test
    public void testRemoveFoodNotIn() {
        breakfast.addFood(food1);
        foodListBefore = breakfast.getFoodList();
        assertEquals(1, foodListBefore.size());
        assertEquals(food1, foodListBefore.get(0));
        breakfast.removeFood(food2);
        foodList = breakfast.getFoodList();
        assertEquals(1, foodList.size());
        assertEquals(food1, foodList.get(0));


    }

    @Test
    public void testRemoveFoodByNameAlreadyIn() {
        breakfast.addFood(food1);
        breakfast.addFood(food2);
        Boolean success = breakfast.removeFoodByName("orange");
        foodList = breakfast.getFoodList();
        assertEquals(1, foodList.size());
        assertEquals(food1, foodList.get(0));
        assertTrue(success);
    }

    @Test
    public void testRemoveFoodByNameNotIn() {
        breakfast.addFood(food1);
        foodListBefore = breakfast.getFoodList();
        assertEquals(1, foodListBefore.size());
        assertEquals(food1, foodListBefore.get(0));
        Boolean success = breakfast.removeFoodByName("orange");
        foodList = breakfast.getFoodList();
        assertEquals(1, foodList.size());
        assertEquals(food1, foodList.get(0));
        assertFalse(success);
    }

    @Test
    public void testIsMealEmpty() {
        assertTrue(breakfast.isMealEmpty());
        foodList = breakfast.getFoodList();
        assertTrue(foodList.isEmpty());

        breakfast.addFood(food2);
        assertFalse(breakfast.isMealEmpty());
        foodList = breakfast.getFoodList();
        assertFalse(foodList.isEmpty());
    }

    @Test
    public void testCalculateCalories() {
        breakfast.addFood(food1);
        breakfast.addFood(food2);
        double totalCalories = breakfast.calculateCalories();
        assertEquals(153, totalCalories);

    }

    @Test
    public void testCalculateCaloriesNoFoodInMeal() {
        double totalCalories = breakfast.calculateCalories();
        assertEquals(0, totalCalories);
    }

    @Test
    public void testGetFoodNameList() {
        breakfast.addFood(food1);
        breakfast.addFood(food2);
        List<String> foodNameList = breakfast.getFoodNameList();
        foodList = breakfast.getFoodList();
        assertEquals(foodList.size(), foodNameList.size());
        assertEquals(food1.getName(), foodNameList.get(0));
        assertEquals(food2.getName(), foodNameList.get(1));
    }
}
