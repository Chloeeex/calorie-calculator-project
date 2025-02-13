package model;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import static org.junit.jupiter.api.Assertions.*;

public class MealOfTheDayTest {
    MealOfTheDay breakfast;
    List<Food> foodList;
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
    public void testAddFood() {
        breakfast.addFood(food1);
        foodList = breakfast.getFoodList();
        assertEquals(1, foodList.size());
        assertEquals(food1, foodList.get(0));

    }

    @Test
    public void testRemoveFood() {
        breakfast.addFood(food1);
        breakfast.addFood(food2);
        breakfast.removeFood(food1);
        foodList = breakfast.getFoodList();
        assertEquals(1, foodList.size());
        assertEquals(food2, foodList.get(0));


    }

    @Test
    public void testCalculateCalories() {
        breakfast.addFood(food1);
        breakfast.addFood(food2);
        double totalCalories = breakfast.calculateCalories();
        assertEquals(153, totalCalories);

    }
}
