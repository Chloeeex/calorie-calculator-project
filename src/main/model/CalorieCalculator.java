package model;

// represent a calorie calculator
public class CalorieCalculator {

    // construct a new calorie calculator with a name and no user, 
    // empty meals(breakfast, lunch, dinner, snacks), no food, and empty food collection
    public CalorieCalculator(String name) {

    }

    // MODIFIES: this
    // EFFECTS: make a new user for this calorie calculator
    public void register(String name) {

    }

    // MODIFIES: this
    // EFFECTS: update height, weight, and age of user of this calorie calculator
    public void updateUserInfo(double height, double weight, int age) {

    }

    // MODIFIES: this
    // EFFECTS: make a new food in this calorie calculator
    public void makeNewFood(String name, double mass, String category) {

    }

    // MODIFIES: food
    // EFFECTS: add nutrition information to food
    public void addNutritionInfo(Food food, double fat, double protein, double carbo, double calorie) {

    }

    // REQUIRES: meal with mealType must be present in this calorie calculator
    // MODIFIES: this
    // EFFECTS: add food to meal with mealType and the food collection, 
    // return true if food has been successfully added
    public Boolean addFoodTo(Food food, String mealType){
        return false;
    }

    // REQUIRES: meal with mealType must be present in this calorie calculator and must not be empty
    // MODIFIES: this
    // EFFECTS: remove food with foodMeal from meal with mealName, 
    // return true if food has been successfully removed
    public Boolean removeFoodByNameFrom(String foodName, String mealType) {
        return false;
    }

    public MealOfTheDay getBreakfast() {
        return null;
    }

    public MealOfTheDay getLunch() {
        return null;
    }

    public MealOfTheDay getDinner() {
        return null;
    }

    public MealOfTheDay getSnacks() {
        return null;
    }

    public User getUser() {
        return null;
    }

    public FoodCollection getFoodCollection() {
        return null;
    }

    public String getName() {
        return null;
    }

    public Food getFood() {
        return null;
    }

}
