package model;

import java.util.ArrayList;
import java.util.List;

// Represent the list of all the food recorded
public class FoodCollection {
    List<Food> collection;

    // EFFECTS: create a new empty food collection
    public FoodCollection() {
        collection = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: add food into the food collection,
    // if food is already in collection, do nothing
    public void addFood(Food food) {
        if (!collection.contains(food)) {
            collection.add(food);
        }
    }

    // EFFECTS: return list of food with given category in this food collection,
    // if no such food found, return null
    public List<Food> getCategory(String category) {
        List<Food> foodList = new ArrayList<>();
        for (Food f : collection) {
            String fCategory = f.getCategory();
            if (fCategory.equals(category)) {
                foodList.add(f);
            }
        }
        if (foodList.isEmpty()) {
            return null;
        }
        return foodList;
    }

    // EFFECTS: return all food in the collection
    public List<Food> getAllFood() {
        return collection;
    }

}
