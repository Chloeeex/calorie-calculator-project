package model;

import java.util.ArrayList;
import java.util.List;

// Represent a collection of food
public class FoodCollection {
    List<Food> collection;

    // EFFECTS: create a new food collection, with empty list of vegetable, fruit, grain, 
    // red meat, and white meat
    public FoodCollection() {
        collection = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: add food into the food collection, corresponding to the food's category
    // if food is already in collection, do nothing
    public void addFood(Food food) {
        if (!collection.contains(food)) {
            collection.add(food);
        }
    }

    // REQUIRES: n <= number of vegetables in this food collection
    // EFFECTS: suggest random n kinds of vegetables from this food collection
    public List<Food> suggestVege(int n) {
        return null;
    }

    // REQUIRES: n <= number of fruits in this food collection
    // EFFECTS: suggest random n kinds of starch from this food collection
    public List<Food> suggestFruit(int n) {
        return null;
    }

    // REQUIRES: n <= number of starch in this food collection
    // EFFECTS: suggest random n kinds of grain from this food collection
    public List<Food> suggestGrain(int n) {
        return null;
    }

    // REQUIRES: n <= number of red meat in this food collection
    // EFFECTS: suggest random n kinds of red meat from this food collection
    public List<Food> suggestRedMeat(int n) {
        return null;
    }

    // REQUIRES: n <= number of white meat in this food collection
    // EFFECTS: suggest random n kinds of white meat from this food collection
    public List<Food> suggestWhiteMeat(int n) {
        return null;
    }

    // EFFECTS: suggest a combinition with v vegetables, f fruits, g grain,
    // rm red meat, wm white meat, from this food collection
    public FoodCollection suggesCombination(int v, int f, int g, int rm, int wm) {
        return null;
    }



    // getters
    public List<Food> getVegeList() {
        return null;
    }

    public List<Food> getFruitList() {
        return null;
    }

    public List<Food> getGrainList() {
        return null;
    }

    public List<Food> getRedMeatList() {
        return null;
    }

    public List<Food> getWhiteMeatList() {
        return null;
    }

}
