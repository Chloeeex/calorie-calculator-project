package model;

// represent a calorie calculator
public class CalorieCalculator {

    String name;
    User user;
    Food food;
    MealOfTheDay breakfast;
    MealOfTheDay lunch;
    MealOfTheDay dinner;
    MealOfTheDay snacks;
    FoodCollection foodCollection;

    // construct a new calorie calculator with a name and no user, 
    // empty meals(breakfast, lunch, dinner, snacks), no food, and empty food collection
    public CalorieCalculator(String name) {
        this.name = name;
        user = null;
        food = null;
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

    // MODIFIES: this
    // EFFECTS: make a new food in this calorie calculator
    public void makeNewFood(String name, double mass, String category) {
        food = new Food(name, mass, category);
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
    public void addFoodTo(Food food, String mealType){
        foodCollection.addFood(food);
        if (mealType.equals("breakfast")) {
            breakfast.addFood(food);
        } else if (mealType.equals("lunch")) {
            lunch.addFood(food);
        } else if (mealType.equals("dinner")) {
            dinner.addFood(food);
        } else if (mealType.equals("snacks")) {
            snacks.addFood(food);
        }
    }

    // REQUIRES: meal with mealType must be present in this calorie calculator and must not be empty
    // MODIFIES: this
    // EFFECTS: remove food with foodMeal from meal with mealName
    public void removeFoodByNameFrom(String foodName, String mealType) {
        if (mealType.equals("breakfast")) {
            breakfast.removeFoodByName(foodName);
        } else if (mealType.equals("lunch")) {
            lunch.removeFoodByName(foodName);
        } else if (mealType.equals("dinner")) {
            dinner.removeFoodByName(foodName);
        } else if (mealType.equals("snacks")) {
            snacks.removeFoodByName(foodName);
        }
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
        } else if (mealType.equals("snacks")) {
            return snacks;
        } else {
            return null;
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

    public Food getFood() {
        return food;
    }

}
