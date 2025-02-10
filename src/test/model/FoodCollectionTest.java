package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

public class FoodCollectionTest {

    FoodCollection collection;
    Food apple;
    Food banana;
    Food cucumber;
    Food pepper;
    Food beef;
    Food lamb;
    Food chicken;
    Food fish;
    Food rice;
    Food bread;

    @BeforeEach
    public void setUp() {
        collection = new FoodCollection();
        apple = new Food("apple", "fruit");
        banana = new Food("banana", "fruit");
        cucumber = new Food("cucumber", "vegetable");
        pepper = new Food("pepper", "vegetable");
        beef = new Food("beef", "redMeat");
        lamb = new Food("lamb", "redMeat");
        chicken = new Food("chicken", "whiteMeat");
        fish = new Food("fish", "whiteMeat");
        rice = new Food("rice", "starch");
        bread = new Food("bread", "starch");
    }

    @Test
    public void testAddFoodNotAlreadyIn() {
        collection.addFood(apple);
        collection.addFood(cucumber);
        List<Food> foodList = collection.getAllFood();
        assertEquals(2, foodList.size());
        assertEquals(apple, foodList.get(0));
        assertEquals(cucumber, foodList.get(1));

    }

    @Test
    public void testAddFoodAlreadyIn() {
        collection.addFood(apple);
        collection.addFood(apple);
        List<Food> foodList = collection.getAllFood();
        assertEquals(1, foodList.size());
        assertEquals(apple, foodList.get(0));
    }

    @Test
    public void testGetCategoryVege() {
        collection.addFood(apple);
        collection.addFood(pepper);
        collection.addFood(rice);
        List<Food> vegeList = collection.getCategory("vegetable");
        assertEquals(1, vegeList.size());
        assertEquals(pepper, vegeList.get(0));
    }

    @Test
    public void testGetCategoryFruit() {
        collection.addFood(apple);
        collection.addFood(banana);
        collection.addFood(rice);
        collection.addFood(beef);
        List<Food> fruitList = collection.getCategory("fruit");
        assertEquals(2, fruitList.size());
        assertEquals(apple, fruitList.get(0));
        assertEquals(banana, fruitList.get(1));
    }

    @Test
    public void testGetCategoryStarch() {
        collection.addFood(fish);
        collection.addFood(bread);
        collection.addFood(rice);
        collection.addFood(beef);
        List<Food> starchList = collection.getCategory("starch");
        assertEquals(2, starchList.size());
        assertEquals(bread, starchList.get(0));
        assertEquals(rice, starchList.get(1));
    }

    @Test
    public void testGetCategoryRedMeat() {
        collection.addFood(fish);
        collection.addFood(lamb);
        collection.addFood(chicken);
        collection.addFood(beef);
        List<Food> redMeatList = collection.getCategory("redMeat");
        assertEquals(2, redMeatList.size());
        assertEquals(lamb, redMeatList.get(0));
        assertEquals(beef, redMeatList.get(1));
    }

    @Test
    public void testGetCategoryWhiteMeat() {
        collection.addFood(fish);
        collection.addFood(apple);
        collection.addFood(chicken);
        collection.addFood(banana);
        List<Food> whiteMeatList = collection.getCategory("whiteMeat");
        assertEquals(2, whiteMeatList.size());
        assertEquals(fish, whiteMeatList.get(0));
        assertEquals(chicken, whiteMeatList.get(1));
    }
}
