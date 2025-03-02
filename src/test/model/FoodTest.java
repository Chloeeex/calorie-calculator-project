package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FoodTest {
    Food food1;

    @BeforeEach
    public void setUp() {
        food1 = new Food("tomato", 100, "vegetable");

    }

    @Test
    public void testConstructor() {
        assertEquals("tomato", food1.getName());
        assertEquals(100, food1.getMass());
        assertEquals(0, food1.getProtein());
        assertEquals(0, food1.getFat());
        assertEquals(0, food1.getCarbohydrate());
        assertEquals(0, food1.getCalorie());
        assertEquals("vegetable", food1.getCategory());
    }

    @Test
    public void testCompareFoodDifferentOneNull() {
        Food food2 = null;
        assertFalse(food1.compareFood(food2));
    }

    @Test
    public void testCompareFoodDifferentByCalorie() {
        food1.setCalorie(15);
        food1.setCarbohydrate(3.3);
        food1.setProtein(0.9);
        food1.setFat(0.2);
        Food food2 = new Food("tomato", 100, "vegetable");
        food2.setCalorie(1);
        food2.setCarbohydrate(3.3);
        food2.setProtein(0.9);
        food2.setFat(0.2);
        assertFalse(food1.compareFood(food2));
    }

    @Test
    public void testCompareFoodDifferentByProtein() {
        food1.setCalorie(15);
        food1.setCarbohydrate(3.3);
        food1.setProtein(0.9);
        food1.setFat(0.2);
        Food food2 = new Food("tomato", 100, "vegetable");
        food2.setCalorie(15);
        food2.setCarbohydrate(3.3);
        food2.setProtein(0.1);
        food2.setFat(0.2);
        assertFalse(food1.compareFood(food2));
    }

    @Test
    public void testCompareFoodDifferentByCarbo() {
        food1.setCalorie(15);
        food1.setCarbohydrate(3.3);
        food1.setProtein(0.9);
        food1.setFat(0.2);
        Food food2 = new Food("tomato", 100, "vegetable");
        food2.setCalorie(15);
        food2.setCarbohydrate(3.0);
        food2.setProtein(0.9);
        food2.setFat(0.2);
        assertFalse(food1.compareFood(food2));
    }

    @Test
    public void testCompareFoodDifferentByFat() {
        food1.setCalorie(15);
        food1.setCarbohydrate(3.3);
        food1.setProtein(0.9);
        food1.setFat(0.2);
        Food food2 = new Food("tomato", 100, "vegetable");
        food2.setCalorie(15);
        food2.setCarbohydrate(3.3);
        food2.setProtein(0.9);
        food2.setFat(0.1);
        assertFalse(food1.compareFood(food2));
    }

    @Test
    public void testCompareFoodDifferentByMass() {
        food1.setCalorie(15);
        food1.setCarbohydrate(3.3);
        food1.setProtein(0.9);
        food1.setFat(0.2);
        Food food2 = new Food("tomato", 10, "vegetable");
        food2.setCalorie(15);
        food2.setCarbohydrate(3.3);
        food2.setProtein(0.9);
        food2.setFat(0.2);
        assertFalse(food1.compareFood(food2));
    }

    @Test
    public void testCompareFoodDifferentByName() {
        food1.setCalorie(15);
        food1.setCarbohydrate(3.3);
        food1.setProtein(0.9);
        food1.setFat(0.2);
        Food food2 = new Food("tomata", 100, "vegetable");
        food2.setCalorie(15);
        food2.setCarbohydrate(3.3);
        food2.setProtein(0.9);
        food2.setFat(0.2);
        assertFalse(food1.compareFood(food2));
    }

    @Test
    public void testCompareFoodDifferentByCategory() {
        food1.setCalorie(15);
        food1.setCarbohydrate(3.3);
        food1.setProtein(0.9);
        food1.setFat(0.2);
        Food food2 = new Food("tomato", 100, "fruit");
        food2.setCalorie(15);
        food2.setCarbohydrate(3.3);
        food2.setProtein(0.9);
        food2.setFat(0.2);
        assertFalse(food1.compareFood(food2));
    }

    @Test
    public void testCompareFoodSame() {
        food1.setCalorie(15);
        food1.setCarbohydrate(3.3);
        food1.setProtein(0.9);
        food1.setFat(0.2);
        Food food2 = new Food("tomato", 100, "vegetable");
        food2.setCalorie(15);
        food2.setCarbohydrate(3.3);
        food2.setProtein(0.9);
        food2.setFat(0.2);
        assertTrue(food1.compareFood(food2));
    }

    @Test
    public void testSetters() {
        food1.setProtein(0.9);
        food1.setFat(0.2);
        food1.setCarbohydrate(3.3);
        food1.setCalorie(15);
        assertEquals(0.9, food1.getProtein());
        assertEquals(0.2, food1.getFat());
        assertEquals(3.3, food1.getCarbohydrate());
        assertEquals(15, food1.getCalorie());
        assertEquals("vegetable", food1.getCategory());

    }

}

