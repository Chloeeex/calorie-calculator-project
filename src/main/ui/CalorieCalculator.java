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

    // MODIFIES: this
    // EFFECTS: add food to a specified meal and to the over food collection
    public void addFoodToMeal() {
        Food food = null;
        System.out.println("what is the name of this food?");
        String foodName = input.next();
        System.out.println("this food is a kind of:");
        System.out.println("v: vegetable");
        System.out.println("f: fruit");
        System.out.println("g: grain");
        System.out.println("rm: red meat");
        System.out.println("wm: white meat");
        String command = input.next();
        if (command == "v") {
            food = new Food(foodName, "vegetable");
        } else if (command == "f") {
            food = new Food(foodName, "fruit");
        } else if (command == "g") {
            food = new Food(foodName, "grain");
        } else if (command == "rm") {
            food = new Food(foodName, "rm");
        } else if (command == "wm") {
            food = new Food(foodName, "wm");
        } else {
            System.out.println("sorry...this kind of food is not supported");
        }

        collection.addFood(food);

        System.out.println("do you want to add this food into:");
        System.out.println("b: breakfast");
        System.out.println("l: lunch");
        System.out.println("d: dinner");
        System.out.println("s: snacks");
        command = input.next();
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

    }

    // EFFECTS: print all food added to meals
    public void viewMeals() {

    }  

    // EFFECTS: get a suggestion of food on specified categories
    public void getSuggestion() {

    }
}
