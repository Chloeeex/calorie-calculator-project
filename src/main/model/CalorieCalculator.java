package model;

import org.json.JSONObject;

import persistence.Writable;

// represent a calorie calculator
public class CalorieCalculator implements Writable {

    private String name;
    private User user;
    private MealOfTheDay breakfast;
    private MealOfTheDay lunch;
    private MealOfTheDay dinner;
    private MealOfTheDay snacks;
    private FoodCollection foodCollection;

    // construct a new calorie calculator with a name and no user,
    // empty meals(breakfast, lunch, dinner, snacks), no food, and empty food
    // collection
    public CalorieCalculator(String name) {
        this.name = name;
        user = null;
        breakfast = new MealOfTheDay("breakfast");
        lunch = new MealOfTheDay("lunch");
        dinner = new MealOfTheDay("dinner");
        snacks = new MealOfTheDay("snacks");
        foodCollection = new FoodCollection();
    }

    // MODIFIES: this
    // EFFECTS: make a new user for this calorie calculator
    public void register(String name) {
        this.user = new User(name);
    }

    // MODIFIES: this
    // EFFECTS: update height, weight, and age of user of this calorie calculator
    public void updateUserInfo(double height, double weight, int age) {
        user.setAge(age);
        user.setHeight(height);
        user.setWeight(weight);
    }

    // EFFECTS: make a new food
    public Food makeNewFood(String name, double mass, String category) {
        return new Food(name, mass, category);
    }

    // MODIFIES: food
    // EFFECTS: add nutrition information to food
    public void addNutritionInfo(Food food, double fat, double protein, double carbo, double calorie) {
        food.setCalorie(calorie);
        food.setCarbohydrate(carbo);
        food.setFat(fat);
        food.setProtein(protein);
    }

    // REQUIRES: meal with mealType must be present in this calorie calculator
    // MODIFIES: this
    // EFFECTS: add food to meal with mealType and the food collection
    public void addFoodTo(Food food, String mealType) {
        addFoodToCollection(food);
        if (mealType.equals("breakfast")) {
            breakfast.addFood(food);
        } else if (mealType.equals("lunch")) {
            lunch.addFood(food);
        } else if (mealType.equals("dinner")) {
            dinner.addFood(food);
        } else {
            snacks.addFood(food);
        }
        EventLog.getInstance().logEvent(new Event("The food " + food.toString() + " is added to " + mealType + "!!"));
    }

    // REQUIRES: food is not already in food collection of this calorie calculator
    // MODIFIES: this
    // EFFECTS: add food into food collection of this calorie calculator
    public void addFoodToCollection(Food food) {
        foodCollection.addFood(food);
    }

    // REQUIRES: meal with mealType must be present in this calorie calculator and
    // must not be empty
    // MODIFIES: this
    // EFFECTS: remove food with foodName from meal with mealType,
    // return true if food is successfully removed
    public Boolean removeFoodByNameFrom(String foodName, String mealType) {
        if (mealType.equals("breakfast")) {
            return breakfast.removeFoodByName(foodName);
        } else if (mealType.equals("lunch")) {
            return lunch.removeFoodByName(foodName);
        } else if (mealType.equals("dinner")) {
            return dinner.removeFoodByName(foodName);
        } else {
            return snacks.removeFoodByName(foodName);
        }
    }

    // REQUIRES: meal with mealType must be present in this calorie calculator and
    // must not be empty
    // MODIFIES: this
    // EFFECTS: remove food from meal with mealType, log the event
    public void removeFoodFrom(Food food, String mealType) {
        if (mealType.equals("breakfast")) {
            breakfast.removeFood(food);
        } else if (mealType.equals("lunch")) {
            lunch.removeFood(food);
        } else if (mealType.equals("dinner")) {
            dinner.removeFood(food);
        } else {
            snacks.removeFood(food);
        }
        EventLog.getInstance()
                .logEvent(new Event("The food " + food.toString() + " is removed from " + mealType + "!!"));
    }

    // EFFECTS: return this as a JSON object
    @Override
    public JSONObject toJson() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("name", name);
        if (user != null) {
            jsonObject.put("user", user.toJson());
        } else {
            jsonObject.put("user", JSONObject.NULL);
        }
        jsonObject.put("breakfast", breakfast.toJson());
        jsonObject.put("lunch", lunch.toJson());
        jsonObject.put("dinner", dinner.toJson());
        jsonObject.put("snacks", snacks.toJson());
        jsonObject.put("foodCollection", foodCollection.toJson());
        return jsonObject;
    }

    public MealOfTheDay getBreakfast() {
        return breakfast;
    }

    public MealOfTheDay getLunch() {
        return lunch;
    }

    public MealOfTheDay getDinner() {
        return dinner;
    }

    public MealOfTheDay getSnacks() {
        return snacks;
    }

    // REQUIRES: mealType must be one of "breakfast", "lunch", "dinner", "snacks"
    // EFFECTS: get meal that has type mealType in this calorie calculator
    public MealOfTheDay getMeal(String mealType) {
        if (mealType.equals("breakfast")) {
            return breakfast;
        } else if (mealType.equals("lunch")) {
            return lunch;
        } else if (mealType.equals("dinner")) {
            return dinner;
        } else {
            return snacks;
        }
    }

    public User getUser() {
        return user;
    }

    public FoodCollection getFoodCollection() {
        return foodCollection;
    }

    public String getName() {
        return name;
    }

}
