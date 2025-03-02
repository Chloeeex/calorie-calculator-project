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
        List<String> vegeNameList = collection.getVegeNameList();
        List<String> fruitNameList = collection.getFruitNameList();
        assertEquals(1, fruitList.size());
        assertEquals(1, fruitNameList.size());
        assertEquals(apple, fruitList.get(0));
        assertEquals("apple", fruitNameList.get(0));
        assertEquals(1, vegeList.size());
        assertEquals(1, vegeNameList.size());
        assertEquals(cucumber, vegeList.get(0));
        assertEquals("cucumber", vegeNameList.get(0));

    }

    @Test
    public void testAddFoodAlreadyIn() {
        collection.addFood(apple);
        collection.addFood(apple);
        collection.addFood(pepper);
        collection.addFood(pepper);
        collection.addFood(rice);
        collection.addFood(rice);
        collection.addFood(beef);
        collection.addFood(beef);
        collection.addFood(fish);
        collection.addFood(fish);
        List<Food> fruitList = collection.getFruitList();
        List<Food> vegeList = collection.getVegeList();
        List<Food> grainList = collection.getGrainList();
        List<Food> redMeatList = collection.getRedMeatList();
        List<Food> whiteMeatList = collection.getWhiteMeatList();
        assertEquals(1, fruitList.size());
        assertEquals(1, vegeList.size());
        assertEquals(1, grainList.size());
        assertEquals(1, redMeatList.size());
        assertEquals(1, whiteMeatList.size());
        assertEquals(apple, fruitList.get(0));
        assertEquals(pepper, vegeList.get(0));
        assertEquals(rice, grainList.get(0));
        assertEquals(beef, redMeatList.get(0));
        assertEquals(fish, whiteMeatList.get(0));
    }

    @Test
    public void testAddFoodSameName() {
        Food apple2 = new Food("apple", 10, "fruit");
        collection.addFood(apple);
        collection.addFood(apple2);
        List<Food> fruitList = collection.getFruitList();
        List<String> fruitNameList = collection.getFruitNameList();
        assertEquals(1, fruitList.size());
        assertEquals(apple, fruitList.get(0));
        assertEquals(1, fruitNameList.size());
        assertEquals("apple", fruitNameList.get(0));

        Food cucumber2 = new Food("cucumber", 10, "vegetable");
        collection.addFood(cucumber);
        collection.addFood(cucumber2);
        List<Food> vegeList = collection.getVegeList();
        List<String> vegeNameList = collection.getVegeNameList();
        assertEquals(1, vegeList.size());
        assertEquals(cucumber, vegeList.get(0));
        assertEquals(1, vegeNameList.size());
        assertEquals("cucumber", vegeNameList.get(0));

        Food rice2 = new Food("rice", 10, "grain");
        collection.addFood(rice);
        collection.addFood(rice2);
        List<Food> grainList = collection.getGrainList();
        List<String> grainNameList = collection.getGrainNameList();
        assertEquals(1, grainList.size());
        assertEquals(rice, grainList.get(0));
        assertEquals(1, grainNameList.size());
        assertEquals("rice", grainNameList.get(0));

        Food lamb2 = new Food("lamb", 10, "redMeat");
        collection.addFood(lamb);
        collection.addFood(lamb2);
        List<Food> redMeatList = collection.getRedMeatList();
        List<String> redMeatNameList = collection.getRedMeatNameList();
        assertEquals(1, redMeatList.size());
        assertEquals(lamb, redMeatList.get(0));
        assertEquals(1, redMeatNameList.size());
        assertEquals("lamb", redMeatNameList.get(0));

        Food fish2 = new Food("fish", 10, "whiteMeat");
        collection.addFood(fish);
        collection.addFood(fish2);
        List<Food> whiteMeatList = collection.getWhiteMeatList();
        List<String> whiteMeatNameList = collection.getWhiteMeatNameList();
        assertEquals(1, whiteMeatList.size());
        assertEquals(fish, whiteMeatList.get(0));
        assertEquals(1, whiteMeatNameList.size());
        assertEquals("fish", whiteMeatNameList.get(0));
    }

    @Test
    public void testAddFoodToListsNotIn() {
        List<Food> foodList = new ArrayList<>();
        List<String> foodNameList = new ArrayList<>();
        collection.addFoodToLists(apple, foodList, foodNameList);
        assertEquals(1, foodList.size());
        assertEquals(apple, foodList.get(0));
        assertEquals(1, foodNameList.size());
        assertEquals("apple", foodNameList.get(0));
    }

    @Test
    public void testAddFoodToListAlreadyIn() {
        List<Food> foodList = new ArrayList<>();
        List<String> foodNameList = new ArrayList<>();
        collection.addFoodToLists(apple, foodList, foodNameList);
        collection.addFoodToLists(apple, foodList, foodNameList);
        assertEquals(1, foodList.size());
        assertEquals(apple, foodList.get(0));
        assertEquals(1, foodNameList.size());
        assertEquals("apple", foodNameList.get(0));
    }

    @Test
    public void testAddFoodList() {
        List<Food> testList = new ArrayList<>();
        testList.add(apple);
        testList.add(cucumber);
        collection.addFoodList(testList);
        List<Food> vegeList = collection.getVegeList();
        List<Food> fruitList = collection.getFruitList();
        List<String> vegeNameList = collection.getVegeNameList();
        List<String> fruitNameList = collection.getFruitNameList();
        assertEquals(1, fruitList.size());
        assertEquals(1, vegeList.size());
        assertEquals(1, fruitNameList.size());
        assertEquals(1, vegeNameList.size());
        assertEquals(apple, fruitList.get(0));
        assertEquals(cucumber, vegeList.get(0));
        assertEquals("apple", fruitNameList.get(0));
        assertEquals("cucumber", vegeNameList.get(0));
        
    }

    @Test
    public void testIsFoodCollectionEmptyHasFruit() {
        assertTrue(collection.isFoodCollectionEmpty());
        collection.addFood(apple);
        assertFalse(collection.isFoodCollectionEmpty());
    }

    @Test
    public void testIsFoodCollectionEmptyHasVege() {
        assertTrue(collection.isFoodCollectionEmpty());
        collection.addFood(cucumber);
        assertFalse(collection.isFoodCollectionEmpty());
    }

    @Test
    public void testIsFoodCollectionEmptyHasGrain() {
        assertTrue(collection.isFoodCollectionEmpty());
        collection.addFood(rice);
        assertFalse(collection.isFoodCollectionEmpty());
    }

    @Test
    public void testIsFoodCollectionEmptyHasRedMeat() {
        assertTrue(collection.isFoodCollectionEmpty());
        collection.addFood(beef);
        assertFalse(collection.isFoodCollectionEmpty());
    }

    @Test
    public void testIsFoodCollectionEmptyHasWhiteMeat() {
        assertTrue(collection.isFoodCollectionEmpty());
        collection.addFood(fish);
        assertFalse(collection.isFoodCollectionEmpty());
    }

    @Test
    public void testIsThereNoVege() {
        assertTrue(collection.isThereNoVege());
        collection.addFood(apple);
        assertTrue(collection.isThereNoVege());
        collection.addFood(pepper);
        assertFalse(collection.isThereNoVege());
    }

    @Test
    public void testIsThereNoFruit() {
        assertTrue(collection.isThereNoFruit());
        collection.addFood(lamb);
        assertTrue(collection.isThereNoFruit());
        collection.addFood(apple);
        assertFalse(collection.isThereNoFruit());
    }

    @Test
    public void testIsThereNoGrain() {
        assertTrue(collection.isThereNoGrain());
        collection.addFood(chicken);
        assertTrue(collection.isThereNoGrain());
        collection.addFood(rice);
        assertFalse(collection.isThereNoGrain());
    }

    @Test
    public void testIsThereNoRedMeat() {
        assertTrue(collection.isThereNoRedMeat());
        collection.addFood(cucumber);
        assertTrue(collection.isThereNoRedMeat());
        collection.addFood(beef);
        assertFalse(collection.isThereNoRedMeat());
    }

    @Test
    public void testIsThereNoWhiteMeat() {
        assertTrue(collection.isThereNoWhiteMeat());
        collection.addFood(lamb);
        assertTrue(collection.isThereNoWhiteMeat());
        collection.addFood(fish);
        assertFalse(collection.isThereNoWhiteMeat());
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
    public void testSuggestVegeChooseZero() {
        collection.addFood(apple);
        collection.addFood(banana);
        collection.addFood(pepper);
        collection.addFood(cucumber);
        collection.addFood(beef);
        collection.addFood(lamb);
        collection.addFood(chicken);
        collection.addFood(rice);
        collection.addFood(bread);
        List<Food> vegeSuggestion = collection.suggestVege(0);
        assertTrue(vegeSuggestion.isEmpty());
    }

    @Test
    public void testCompareCollectionsDifferent() {
        FoodCollection collec2 = new FoodCollection();
        collec2.addFood(pepper);
        assertFalse(collection.compareCollections(collec2));
        collection.addFood(beef);
        assertFalse(collection.compareCollections(collec2));
        FoodCollection collec3 = new FoodCollection();
        FoodCollection collec4 = new FoodCollection();
        collec3.addFood(apple);
        collec4.addFood(banana);
        assertFalse(collec3.compareCollections(collec4));
        FoodCollection collec5 = new FoodCollection();
        FoodCollection collec6 = new FoodCollection();
        collec5.addFood(fish);
        collec6.addFood(chicken);
        assertFalse(collec5.compareCollections(collec6));
        FoodCollection collec7 = new FoodCollection();
        FoodCollection collec8 = new FoodCollection();
        collec7.addFood(rice);
        collec8.addFood(bread);
        assertFalse(collec7.compareCollections(collec8));
        FoodCollection collec9 = new FoodCollection();
        FoodCollection collec10 = new FoodCollection();
        collec9.addFood(beef);
        collec10.addFood(lamb);
        assertFalse(collec9.compareCollections(collec10));
    }

    @Test
    public void testCompareCollectionsSame() {
        FoodCollection collec2 = new FoodCollection();
        assertTrue(collection.compareCollections(collec2));
        collection.addFood(fish);
        collec2.addFood(fish);
        assertTrue(collection.compareCollections(collec2));
    }

    @Test
    public void testCompareFoodListsDifferentSize() {
        List<Food> fl1 = new ArrayList<>();
        List<Food> fl2 = new ArrayList<>();
        fl1.add(apple);
        fl2.add(apple);
        fl2.add(banana);
        assertFalse(collection.compareFoodLists(fl1, fl2));
    }

    @Test
    public void testCompareFoodListsDifferentContain() {
        List<Food> fl1 = new ArrayList<>();
        List<Food> fl2 = new ArrayList<>();
        fl1.add(apple);
        fl2.add(banana);
        assertFalse(collection.compareFoodLists(fl1, fl2));
    }

    @Test
    public void testCompareFoodListsDifferentOneEmpty() {
        List<Food> fl1 = new ArrayList<>();
        List<Food> fl2 = new ArrayList<>();
        fl1.add(apple);
        assertFalse(collection.compareFoodLists(fl1, fl2));
        List<Food> fl3 = new ArrayList<>();
        List<Food> fl4 = new ArrayList<>();
        fl4.add(apple);
        assertFalse(collection.compareFoodLists(fl3, fl4));
    }

    @Test
    public void testCompareFoodListsSame() {
        List<Food> fl1 = new ArrayList<>();
        List<Food> fl2 = new ArrayList<>();
        assertTrue(collection.compareFoodLists(fl1, fl2));
        fl1.add(beef);
        fl2.add(beef);
        assertTrue(collection.compareFoodLists(fl1, fl2));
        fl1.add(rice);
        fl2.add(rice);
        assertTrue(collection.compareFoodLists(fl1, fl2));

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
    public void testSuggestFruitChooseZero() {
        collection.addFood(apple);
        collection.addFood(banana);
        collection.addFood(pepper);
        collection.addFood(cucumber);
        collection.addFood(beef);
        collection.addFood(lamb);
        collection.addFood(chicken);
        collection.addFood(rice);
        collection.addFood(bread);
        List<Food> fruitSuggestion = collection.suggestFruit(0);
        assertTrue(fruitSuggestion.isEmpty());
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
    public void testSuggestGrainChooseZero() {
        collection.addFood(apple);
        collection.addFood(banana);
        collection.addFood(pepper);
        collection.addFood(cucumber);
        collection.addFood(beef);
        collection.addFood(lamb);
        collection.addFood(chicken);
        collection.addFood(rice);
        collection.addFood(bread);
        List<Food> grainSuggestion = collection.suggestGrain(0);
        assertTrue(grainSuggestion.isEmpty());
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
    public void voidtestSuggestRedMeatChooseZero() {
        collection.addFood(apple);
        collection.addFood(banana);
        collection.addFood(pepper);
        collection.addFood(cucumber);
        collection.addFood(beef);
        collection.addFood(lamb);
        collection.addFood(chicken);
        collection.addFood(rice);
        collection.addFood(bread);
        List<Food> redMeatSuggestion = collection.suggestRedMeat(0);
        assertTrue(redMeatSuggestion.isEmpty());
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
    public void voidtestSuggestWhiteMeatChooseZero() {
        collection.addFood(apple);
        collection.addFood(banana);
        collection.addFood(pepper);
        collection.addFood(cucumber);
        collection.addFood(beef);
        collection.addFood(lamb);
        collection.addFood(chicken);
        collection.addFood(rice);
        collection.addFood(bread);
        List<Food> whiteMeatSuggestion = collection.suggestWhiteMeat(0);
        assertTrue(whiteMeatSuggestion.isEmpty());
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
