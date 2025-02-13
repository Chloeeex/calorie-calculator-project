package ui;

import java.util.Scanner;

import model.Food;
import model.FoodCollection;
import model.MealOfTheDay;
import model.User;

// Represent the calorie calculator application
public class CalorieCalculator {

    private User user;
    private MealOfTheDay breakfast;
    private MealOfTheDay lunch;
    private MealOfTheDay dinner;
    private MealOfTheDay snacks;
    private FoodCollection collection;
    private Scanner input;

    // EFFECTS: run the calorie callculator application
    public CalorieCalculator() {
        start();
    }

    // EFFECTS: process the use input
    public void start() {
        boolean isRunning = true;
        String command = null;

        while (isRunning) {
            displayOptions();
            command = input.next();

        }
    }

    // EFFECTS: display available options
    public void displayOptions() {

    }

    // EFFECTS: process user command
    public void processCommand() {

    }

    // MODIFIES: this
    // EFFECTS: register a new user for this app
    public void register() {
        System.out.println("please provide your name: ");
        String name = input.next();
        user = new User(name);
        System.out.println("you have been registered as a new user!");
    }

    // MODIFIES: this
    // EFFECTS: update information about the user
    public void updateUserInfo() {
        if (user == null) {
            System.out.println("please register first!");
        } else {
            System.out.println("what is your height in cm?");
            String stringHeight = input.nextLine();
            double height = Double.parseDouble(stringHeight);
            user.setHeight(height);
            System.out.println("your height has been updated!");

            System.out.println("what is your weight in kg?");
            String stringWeight = input.nextLine();
            double weight = Double.parseDouble(stringWeight);
            user.setWeight(weight);
            System.out.println("your weight has been updated!");

            System.out.println("what is your age?");
            String stringAge = input.next();
            int age = Integer.parseInt(stringAge);
            user.setAge(age);
            System.out.println("your age has been updated!");
            System.out.println("all information has been updated!");
        }

    }

    // MODIFIES: food
    // EFFECTS: make a new food, add nutrition info, and add it into a meal and the
    // food collection
    public void processNewFood() {
        Food food = null;
        System.out.println("what is the name of this food?");
        String foodName = input.next();
        System.out.println("how much did you eat (in g)?");
        String stringMass = input.next();
        double mass = Double.parseDouble(stringMass);

        System.out.println("this food is a kind of:");
        System.out.println("v: vegetable");
        System.out.println("f: fruit");
        System.out.println("g: grain");
        System.out.println("rm: red meat");
        System.out.println("wm: white meat");
        String command = input.next();
        if (command == "v") {
            food = new Food(foodName, mass, "vegetable");
        } else if (command == "f") {
            food = new Food(foodName, mass, "fruit");
        } else if (command == "g") {
            food = new Food(foodName, mass, "grain");
        } else if (command == "rm") {
            food = new Food(foodName, mass, "rm");
        } else if (command == "wm") {
            food = new Food(foodName, mass, "wm");
        } else {
            System.out.println("sorry...this kind of food is not supported");
        }

        addNutritionInfo(food);
        addFoodToMeal(food);
    }

    // MODIFIES: food
    // EFFECTS: add nutrition information of food
    public void addNutritionInfo(Food food) {
        System.out.println("how much calorie does this food have in kcal/100g?");
        String stringCalorie = input.next();
        double calorie = Double.parseDouble(stringCalorie);
        food.setCalorie(calorie);
        System.out.println("how much carbohydrate content does this food have in g/100g?");
        String stringCarbo = input.next();
        double carbo = Double.parseDouble(stringCarbo);
        food.setCarbohydrate(carbo);
        System.out.println("how much protein content does this food have in g/100g?");
        String stringProtein = input.next();
        double protein = Double.parseDouble(stringProtein);
        food.setProtein(protein);
        System.out.println("how much fat content does this food have in g/100g?");
        String stringFat = input.next();
        double fat = Double.parseDouble(stringFat);
        food.setFat(fat);
        System.out.println("nutrition information of this food is recorded!");

    }

    // MODIFIES: this
    // EFFECTS: add food to a specified meal and to the food collection
    public void addFoodToMeal(Food food) {

        collection.addFood(food);

        System.out.println("do you want to add this food into:");
        System.out.println("b: breakfast");
        System.out.println("l: lunch");
        System.out.println("d: dinner");
        System.out.println("s: snacks");
        String command = input.next();
        if (command == "b") {
            breakfast.addFood(food);
        } else if (command == "l") {
            lunch.addFood(food);
        } else if (command == "d") {
            dinner.addFood(food);
        } else if (command == "s") {
            snacks.addFood(food);
        } else {
            System.out.println("please specify which meal you want to add this food to");
        }
        System.out.println("this food has been added!");

    }

    // MODIFIES: this
    // EFFECTS: remove food from a specified meal
    public void removeFoodFromMeal() {
        MealOfTheDay meal = null;
        System.out.println("which meal do you want to remove a food from?");
        System.out.println("b: breakfast");
        System.out.println("l: lunch");
        System.out.println("d: dinner");
        System.out.println("s: snacks");
        String command = input.next();
        if (command == "b") {
            meal = breakfast;
        } else if (command == "l") {
            meal = lunch;
        } else if (command == "d") {
            meal = dinner;
        } else if (command == "s") {
            meal = snacks;
        } else {
            System.out.println("please specify which meal you want to remove a food");
        }
        System.out.println("what is the name of food you want to remove?");
        String foodName = input.next();
        Boolean success = meal.removeFoodByName(foodName);
        if (!success) {
            System.out.println("this food is not in " + meal.getType());
        }
    }

    // EFFECTS: print all food added to meals
    public void viewMeals() {
        System.out.println("breakfast: ");
        System.out.println(breakfast.getFoodNameList());
        System.out.println("lunch: ");
        System.out.println(lunch.getFoodNameList());
        System.out.println("dinner: ");
        System.out.println(dinner.getFoodNameList());
        System.out.println("snacks: ");
        System.out.println(snacks.getFoodNameList());
    }

    // EFFECTS: generate a suggestion of food on specified categories
    public void generateSuggestion() {
        System.out.println("how many types of vegetable do you want for this meal?");
        String vString = input.next();
        int v = Integer.parseInt(vString);
        System.out.println("how many types of fruit do you want for this meal?");
        String fString = input.next();
        int f = Integer.parseInt(fString);
        System.out.println("how many types of grain do you want for this meal?");
        String gString = input.next();
        int g = Integer.parseInt(gString);
        System.out.println("how many types of red meat do you want for this meal?");
        String rmString = input.next();
        int rm = Integer.parseInt(rmString);
        System.out.println("how many types of white meat do you want for this meal?");
        String wmString = input.next();
        int wm = Integer.parseInt(wmString);
        System.out.println("generating new combination...");
        FoodCollection combination = collection.suggestCombination(v, f, g, rm, wm);
    }
}
