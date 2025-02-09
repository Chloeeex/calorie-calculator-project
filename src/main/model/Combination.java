package model;

import java.util.List;

// Represent a combination of food, consists of vegetables, fruits, starch, red meat, white meat, 
// other food, egg, and milk.
public class Combination {

    // EFFECTS: make a new combination with no selection of any type of food
    public Combination() {

    }

    // MODIFIES: this
    // EFFECTS: add the vege to this combination
    public void addVege(Food vege) {

    }

    // MODIFIES: this
    // EFFECTS: add the fruit to this combination
    public void addFruit(Food fruit) {

    }

    // MODIFIES: this
    // EFFECTS: add the starch to this combination
    public void addStarch(Food starch) {

    }

    // MODIFIES: this
    // EFFECTS: add the red meat to this combination
    public void addRedMeat(Food redMeat) {

    }

    // MODIFIES: this
    // EFFECTS: add the white meat to this combination
    public void addWhiteMeat(Food whiteMeat) {

    }

    // MODIFIES: this
    // EFFECTS: mark this combination as having one egg
    public void addEgg() {

    }

    // REQUIRES: amount <= number of vegetables in food collection
    // EFFECTS: suggest random n kinds of vegetables from food collection 
    public List<Food> suggestVege(int n) {
        return null;
    }

    // REQUIRES: amount <= number of fruits in food collection
    // EFFECTS: suggest random n kinds of starch from food collection 
    public List<Food> suggestFruit(int n) {
        return null;
    }

    // REQUIRES: amount <= number of starch in food collection
    // EFFECTS: suggest random n kinds of starch from food collection 
    public List<Food> suggestStarch(int n) {
        return null;
    }

    // REQUIRES: amount <= number of red meat in food collection
    // EFFECTS: suggest random n kinds of red meat from food collection 
    public List<Food> suggestRedMeat(int n) {
        return null;
    }

    // REQUIRES: amount <= number of white meat in food collection
    // EFFECTS: suggest random n kinds of white meat from food collection 
    public List<Food> suggestWhiteMeat(int n) {
        return null;
    }

    // EFFECTS: suggest a combinition with v vegetables, f fruits, s starch, 
    // rm red meat, wm white meat, with or without egg
    public Combination suggesCombination(int v, int f, int s, int rm, int wm, Boolean egg) {
        return null;
    }
}
