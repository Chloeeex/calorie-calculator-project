package ui;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

import model.CalorieCalculator;
import model.Food;
import model.FoodCollection;
import model.MealOfTheDay;
import model.User;
import persistence.JsonReader;
import persistence.JsonWriter;

// Represent the calorie calculator application
public class CalorieCalculatorApp {

    private static final String JSON_STORE = "./data/calorieCalculator.json";
    private CalorieCalculator cc;
    private JsonWriter writer;
    private JsonReader reader;
    private Scanner input;

    // EFFECTS: initialize and run the calorie callculator application
    public CalorieCalculatorApp() {
        input = new Scanner(System.in);
        cc = new CalorieCalculator("name");
        writer = new JsonWriter(JSON_STORE);
        reader = new JsonReader(JSON_STORE);
        start();
    }

    // EFFECTS: process the use input
    public void start() {
        boolean isRunning = true;
        String command = null;

        while (isRunning) {
            displayOptions();
            command = input.next();

            if (command.equals("close")) {
                System.out.println("closing the app...");
                isRunning = false;
            } else {
                processCommand(command);
            }

        }
    }

    // EFFECTS: display available options
    public void displayOptions() {
        System.out.println("what would you like to do today?");
        System.out.println("r: register as a new user");
        System.out.println("u: update user information");
        System.out.println("check: check current user information");
        System.out.println("add: add a new food to a meal");
        System.out.println("remove: remove a food from a meal");
        System.out.println("view: view all food eaten today");
        System.out.println("collection: view all food recorded");
        System.out.println("s: suggest a new meal based on types of food selected");
        System.out.println("save: save calorie calculator to file");
        System.out.println("load: load calorie calculator from file");
        System.out.println("close: close the app");
    }

    // EFFECTS: process user command
    public void processCommand(String command) {
        if (command.equals("r")) {
            register();
        } else if (command.equals("u")) {
            updateUserInfo();
        } else if (command.equals("add")) {
            processFoodAddition();
        } else if (command.equals("remove")) {
            removeFoodFromMeal();
        } else if (command.equals("view")) {
            viewMeals();
        } else if (command.equals("s")) {
            generateSuggestion();
        } else if (command.equals("save")) {
            saveCalorieCalculator();
        } else if (command.equals("load")) {
            loadCalorieCalculator();
        } else if (command.equals("check")) {
            printUserInfo();
        } else if (command.equals("collection")) {
            viewFoodCollection();
        } else {
            System.out.println("invalid command...");
        }
    }

    // MODIFIES: this
    // EFFECTS: register a new user for this app
    public void register() {
        System.out.println("please provide your name: ");
        String name = input.next();
        cc.register(name);
        System.out.println("you have been registered as a new user!");
    }

    // MODIFIES: this
    // EFFECTS: update information about the user
    public void updateUserInfo() {
        if (cc.getUser() == null) {
            System.out.println("please register first!");
        } else {
            System.out.println("what is your height in cm?");
            double height = input.nextDouble();

            System.out.println("what is your weight in kg?");
            double weight = input.nextDouble();

            System.out.println("what is your age?");
            int age = input.nextInt();

            cc.updateUserInfo(height, weight, age);

            System.out.println("all information has been updated!");
        }

    }

    // EFFECTS: print current user information
    public void printUserInfo() {
        User user = cc.getUser();
        if (user == null) {
            System.out.println("There is no user");
            return;
        }
        System.out.println("user: ");
        System.out.println("name: " + user.getName());
        if (user.getWeight() <= 0) {
            System.out.println("weight: not been added yet");
        } else {
            System.out.println("weight: " + user.getWeight() + " kg");
        }
        if (user.getHeight() <= 0) {
            System.out.println("height: not been added yet");
        } else {
            System.out.println("height: " + user.getHeight() + " cm");
        }
        if (user.getAge() <= 0) {
            System.out.println("age: not been added yet");
        } else {
            System.out.println("age: " + user.getAge());
        }
    }

    // MODIFIES: this
    // EFFECTS: make a new food, add nutrition info, and add it into a meal and the
    // food collection
    public void processFoodAddition() {
        Food newFood = makeNewFood();
        while (newFood == null) {
            newFood = makeNewFood();
        }

        addNutritionInfo(newFood);

        Boolean successAddFood = addFoodToMeal(newFood);
        while (!successAddFood) {
            successAddFood = addFoodToMeal(newFood);
        }
    }

    // EFFECTS: make a new food, return the new food if the food is successfuly
    // made,
    // return null if not
    public Food makeNewFood() {
        System.out.println("what is the name of this food?");
        String foodName = input.next();
        System.out.println("how much did you eat (in g)?");
        double mass = input.nextDouble();
        System.out.println("this food is a kind of:");
        displayFoodCategories();
        String command = input.next();
        if (command.equals("v")) {
            command = "vegetable";
        } else if (command.equals("f")) {
            command = "fruit";
        } else if (command.equals("g")) {
            command = "grain";
        } else if (command.equals("rm")) {
            command = "redMeat";
        } else if (command.equals("wm")) {
            command = "whiteMeat";
        } else {
            System.out.println("sorry...this kind of food is not supported");
            return null;
        }
        System.out.println("new food has been made!");
        return cc.makeNewFood(foodName, mass, command);
    }

    // MODIFIES: this
    // EFFECTS: add nutrition information to food
    public void addNutritionInfo(Food food) {
        System.out.println("how much calorie does this food have in kcal/100g?");
        double calorie = input.nextDouble();
        System.out.println("how much carbohydrate content does this food have in g/100g?");
        double carbo = input.nextDouble();
        System.out.println("how much protein content does this food have in g/100g?");
        double protein = input.nextDouble();
        System.out.println("how much fat content does this food have in g/100g?");
        double fat = input.nextDouble();
        cc.addNutritionInfo(food, fat, protein, carbo, calorie);
        System.out.println("nutrition information of this food is recorded!");

    }

    // MODIFIES: this
    // EFFECTS: add food to a specified meal and to the food collection, return true
    // if the
    // food is successfully added, return false if not
    public Boolean addFoodToMeal(Food food) {
        System.out.println("do you want to add this food into:");
        displayMealOptions();
        String command = input.next();
        if (command.equals("b")) {
            cc.addFoodTo(food, "breakfast");
        } else if (command.equals("l")) {
            cc.addFoodTo(food, "lunch");
        } else if (command.equals("d")) {
            cc.addFoodTo(food, "dinner");
        } else if (command.equals("s")) {
            cc.addFoodTo(food, "snacks");
        } else {
            System.out.println("please specify which meal you want to add this food to.");
            return false;
        }
        System.out.println("this food has been added!");
        return true;

    }

    // MODIFIES: this
    // EFFECTS: remove a food from a specified meal
    public void removeFoodFromMeal() {
        String mealType = specifyMealToRemoveFood();
        MealOfTheDay meal = cc.getMeal(mealType);
        if (meal.isMealEmpty()) {
            System.out.println("there is no food can be removed from " + meal.getType());
            return;
        }

        System.out.println("what is the name of food you want to remove?");
        String foodName = input.next();
        if (cc.removeFoodByNameFrom(foodName, mealType)) {
            System.out.println("this food has been removed from " + meal.getType());
        } else {
            System.out.println("this food is not in " + meal.getType());
        }
    }

    // EFFECTS: specify a type of meal to remove a food from
    public String specifyMealToRemoveFood() {
        String mealType = null;
        System.out.println("which meal do you want to remove a food from?");
        displayMealOptions();
        while (true) {
            String command = input.next();
            if (command.equals("b")) {
                mealType = "breakfast";
                break;
            } else if (command.equals("l")) {
                mealType = "lunch";
                break;
            } else if (command.equals("d")) {
                mealType = "dinner";
                break;
            } else if (command.equals("s")) {
                mealType = "snacks";
                break;
            } else {
                System.out.println("please specify which meal you want to remove a food");
            }
        }
        return mealType;
    }

    // EFFECTS: print all food added to meals
    public void viewMeals() {
        MealOfTheDay breakfast = cc.getBreakfast();
        MealOfTheDay lunch = cc.getLunch();
        MealOfTheDay dinner = cc.getDinner();
        MealOfTheDay snacks = cc.getSnacks();
        System.out.println("breakfast: ");
        System.out.println(breakfast.getFoodNameList());
        System.out.println("lunch: ");
        System.out.println(lunch.getFoodNameList());
        System.out.println("dinner: ");
        System.out.println(dinner.getFoodNameList());
        System.out.println("snacks: ");
        System.out.println(snacks.getFoodNameList());
    }

    // EFFECTS: print all food added to food collection
    public void viewFoodCollection() {
        FoodCollection collection = cc.getFoodCollection();
        System.out.println("vegetables: " + collection.getVegeNameList());
        System.out.println("fruits: " + collection.getFruitNameList());
        System.out.println("grains: " + collection.getGrainNameList());
        System.out.println("red meat: " + collection.getRedMeatNameList());
        System.out.println("white meat: " + collection.getWhiteMeatNameList());
    }

    // REQUIRES: the number of food wanted in each category
    // can not exceed the number of currently available food
    // EFFECTS: generate a combination of food given number of food wanted in each
    // cateory
    public void generateSuggestion() {
        FoodCollection collection = cc.getFoodCollection();
        System.out.println("how many types of vegetable do you want for this meal?");
        System.out.println("there are currently " + collection.getVegeListSize() + " vegetables available");
        int v = input.nextInt();
        System.out.println("how many types of fruit do you want for this meal?");
        System.out.println("there are currently " + collection.getFruitListSize() + " fruits available");
        int f = input.nextInt();
        System.out.println("how many types of grain do you want for this meal?");
        System.out.println("there are currently " + collection.getGrainListSize() + " grain available");
        int g = input.nextInt();
        System.out.println("how many types of red meat do you want for this meal?");
        System.out.println("there are currently " + collection.getRedMeatListSize() + " red meat available");
        int rm = input.nextInt();
        System.out.println("how many types of white meat do you want for this meal?");
        System.out.println("there are currently " + collection.getWhiteMeatListSize() + " white meat available");
        int wm = input.nextInt();
        System.out.println("generating new combination...");
        FoodCollection combination = collection.suggestCombination(v, f, g, rm, wm);
    }

    // EFFECTS: save this calorie calculator to file
    public void saveCalorieCalculator() {
        try {
            writer.open();
            writer.write(cc);
            writer.close();
            System.out.println("calorie calculator: " + cc.getName() + " has been saved to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("can't save calorie calculator");
        }
    }

    // MODIFIES: this
    // EFFECTS: load calorie calculator from file
    public void loadCalorieCalculator() {
        try {
            this.cc = reader.read();
            System.out.println("calorie calculator: " + cc.getName() + " has been loaded from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("can't load calorie calculator");
        }
    }

    // EFFECTS: display categories that could be assigned to a new food
    public void displayFoodCategories() {
        System.out.println("v: vegetable");
        System.out.println("f: fruit");
        System.out.println("g: grain");
        System.out.println("rm: red meat");
        System.out.println("wm: white meat");
    }

    // EFFECTS: display name of meals that can be selected
    public void displayMealOptions() {
        System.out.println("b: breakfast");
        System.out.println("l: lunch");
        System.out.println("d: dinner");
        System.out.println("s: snacks");
    }
}
