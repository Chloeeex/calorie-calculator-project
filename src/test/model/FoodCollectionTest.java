package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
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
        rice = new Food("rice", "grain");
        bread = new Food("bread", "grain");

    }

    @Test
    public void testConstructor() {
        List<Food> vegeList = collection.getVegeList();
        List<Food> fruitList = collection.getFruitList();
        List<Food> grainList = collection.getGrainList();
        List<Food> redMeatList = collection.getRedMeatList();
        List<Food> whiteMeatList = collection.getWhiteMeatList();
        assertTrue(vegeList.isEmpty());
        assertTrue(fruitList.isEmpty());
        assertTrue(grainList.isEmpty());
        assertTrue(redMeatList.isEmpty());
        assertTrue(whiteMeatList.isEmpty());
    }

    @Test
    public void testAddFoodNotAlreadyIn() {
        collection.addFood(apple);
        collection.addFood(cucumber);
        List<Food> vegeList = collection.getVegeList();
        List<Food> fruitList = collection.getFruitList();
        assertEquals(1, fruitList.size());
        assertEquals(apple, fruitList.get(0));
        assertEquals(1, vegeList.size());
        assertEquals(cucumber, vegeList.get(0));

    }

    @Test
    public void testAddFoodAlreadyIn() {
        collection.addFood(apple);
        collection.addFood(apple);
        List<Food> fruitList = collection.getFruitList();
        assertEquals(1, fruitList.size());
        assertEquals(apple, fruitList.get(0));
    }

    @Test
    public void testAddFoodList() {
        List<Food> testList = new ArrayList<>();
        testList.add(apple);
        testList.add(cucumber);
        collection.addFoodList(testList);
        List<Food> vegeList = collection.getVegeList();
        List<Food> fruitList = collection.getFruitList();
        assertEquals(1, fruitList.size());
        assertEquals(1, vegeList.size());
        assertEquals(apple, fruitList.get(0));
        assertEquals(cucumber, vegeList.get(0));
    }

  
    @Test
    public void testSuggestVege() {
        collection.addFood(apple);
        collection.addFood(banana);
        collection.addFood(pepper);
        collection.addFood(cucumber);
        collection.addFood(beef);
        collection.addFood(lamb);
        collection.addFood(chicken);
        collection.addFood(rice);
        collection.addFood(bread);
        List<Food> vegeSuggestion = collection.suggestVege(1);
        assertEquals(1, vegeSuggestion.size());
        Food vege = vegeSuggestion.get(0);
        assertEquals("vegetable", vege.getCategory());
    }

    @Test
    public void testSuggestFruit() {
        collection.addFood(apple);
        collection.addFood(banana);
        collection.addFood(pepper);
        collection.addFood(cucumber);
        collection.addFood(beef);
        collection.addFood(lamb);
        collection.addFood(chicken);
        collection.addFood(rice);
        collection.addFood(bread);
        List<Food> fruitSuggestion = collection.suggestFruit(1);
        assertEquals(1, fruitSuggestion.size());
        Food fruit = fruitSuggestion.get(0);
        assertEquals("fruit", fruit.getCategory());
    }

    @Test
    public void testSuggestGrain() {
        collection.addFood(apple);
        collection.addFood(banana);
        collection.addFood(pepper);
        collection.addFood(cucumber);
        collection.addFood(beef);
        collection.addFood(lamb);
        collection.addFood(chicken);
        collection.addFood(rice);
        collection.addFood(bread);
        List<Food> grainSuggestion = collection.suggestGrain(1);
        assertEquals(1, grainSuggestion.size());
        Food grain = grainSuggestion.get(0);
        assertEquals("grain", grain.getCategory());
    }

    @Test
    public void voidtestSuggestRedMeat() {
        collection.addFood(apple);
        collection.addFood(banana);
        collection.addFood(pepper);
        collection.addFood(cucumber);
        collection.addFood(beef);
        collection.addFood(lamb);
        collection.addFood(chicken);
        collection.addFood(rice);
        collection.addFood(bread);
        List<Food> redMeatSuggestion = collection.suggestRedMeat(1);
        assertEquals(1, redMeatSuggestion.size());
        Food redMeat = redMeatSuggestion.get(0);
        assertEquals("redMeat", redMeat.getCategory());
    }

    @Test
    public void voidtestSuggestWhiteMeat() {
        collection.addFood(apple);
        collection.addFood(banana);
        collection.addFood(pepper);
        collection.addFood(cucumber);
        collection.addFood(beef);
        collection.addFood(lamb);
        collection.addFood(chicken);
        collection.addFood(rice);
        collection.addFood(bread);
        List<Food> whiteMeatSuggestion = collection.suggestWhiteMeat(1);
        assertEquals(1, whiteMeatSuggestion.size());
        Food whiteMeat = whiteMeatSuggestion.get(0);
        assertEquals("whiteMeat", whiteMeat.getCategory());
    }

    @Test
    public void voidtestSuggestCombinationSomeNoChioce() {
        collection.addFood(apple);
        collection.addFood(banana);
        collection.addFood(pepper);
        collection.addFood(cucumber);
        collection.addFood(beef);
        collection.addFood(lamb);
        collection.addFood(chicken);
        collection.addFood(rice);
        collection.addFood(bread);
        FoodCollection combo = collection.suggestCombination(2, 0, 1, 0, 1);
        List<Food> vegeList = combo.getVegeList();
        List<Food> fruitList = combo.getFruitList();
        List<Food> grainList = combo.getGrainList();
        List<Food> redMeatList = combo.getRedMeatList();
        List<Food> whiteMeatList = combo.getWhiteMeatList();
        assertEquals(2, vegeList.size());
        assertEquals(0, fruitList.size());
        assertEquals(1, grainList.size());
        assertEquals(0, redMeatList.size());
        assertEquals(1, whiteMeatList.size());
    }

    @Test
    public void testSuggestCombinationAllChosen() {
        collection.addFood(apple);
        collection.addFood(banana);
        collection.addFood(pepper);
        collection.addFood(cucumber);
        collection.addFood(beef);
        collection.addFood(lamb);
        collection.addFood(chicken);
        collection.addFood(rice);
        collection.addFood(bread);
        FoodCollection combo = collection.suggestCombination(1, 1, 1, 1, 1);
        List<Food> vegeList = combo.getVegeList();
        List<Food> fruitList = combo.getFruitList();
        List<Food> grainList = combo.getGrainList();
        List<Food> redMeatList = combo.getRedMeatList();
        List<Food> whiteMeatList = combo.getWhiteMeatList();
        assertEquals(1, vegeList.size());
        assertEquals(1, fruitList.size());
        assertEquals(1, grainList.size());
        assertEquals(1, redMeatList.size());
        assertEquals(1, whiteMeatList.size());
    }

    @Test
    public void testGetListsSizes() {
        collection.addFood(apple);
        collection.addFood(banana);
        collection.addFood(pepper);
        collection.addFood(cucumber);
        collection.addFood(beef);
        collection.addFood(lamb);
        collection.addFood(chicken);
        collection.addFood(rice);
        collection.addFood(bread);
        assertEquals(2, collection.getVegeListSize());
        assertEquals(2, collection.getFruitListSize());
        assertEquals(2, collection.getRedMeatListSize());
        assertEquals(1, collection.getWhiteMeatListSize());
        assertEquals(2, collection.getGrainListSize());
    }
}
