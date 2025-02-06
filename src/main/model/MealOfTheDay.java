package model;

// Represent a list of food consumed a meal, with a type (breakfast, lunch, dinner, snacks)
public class MealOfTheDay {

    // EFFECTS: create a new meal with a type (one of breakfast, lunch, dinner, snacks)
    public MealOfTheDay(String type) {

    }

    // REQUIRES: this is not empty
    // EFFECTS: calculate total calories intake of this meal (in kcal)
    public double calculateCalories() {
        return 0.0; //stub
    }

    // REQUIRES: food is NOT already in this meal
    // MODIFIES: this
    // EFFECTS: add a food into this meal
    public void addFood(Food food) {

    }

    // REQUIRES: food is already in this meal
    // MODIFIES: this
    // EFFECTS: remove a food from this meal
    public void removeFood(Food food) {

    }
}
