package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FoodTest {
    Food food1;
    Food food2;

    @BeforeEach
    public void setUp() {
        food1 = new Food("tomato", 100);

    }

    @Test
    public void testConstructor() {
        assertEquals("tomato", food1.getName());
        assertEquals(100, food1.getMass());
        assertEquals(0, food1.getProtein());
        assertEquals(0, food1.getFat());
        assertEquals(0, food1.getCarbohydrate());
        assertEquals(0, food1.getCalorie());
        assertEquals(null, food1.getCategory());
        
    }

    @Test
    public void testSetters() {
        food1.setProtein(0.9);
        food1.setFat(0.2);
        food1.setCarbohydrate(3.3);
        food1.setCalorie(15);
        food1.setCategory("vegetable");
        assertEquals(0.9, food1.getProtein());
        assertEquals(0.2, food1.getFat());
        assertEquals(3.3, food1.getCarbohydrate());
        assertEquals(15, food1.getCalorie());
        assertEquals("vegetable", food1.getCategory());

    }

}

