package ui;

import java.util.Scanner;

import model.Food;
import model.FoodCollection;
import model.MealOfTheDay;
import model.User;

// Represent the calorie calculator application
public class CalorieCalculator {

    private User user;
    private Food food;
    private MealOfTheDay breakfast;
    private MealOfTheDay lunch;
    private MealOfTheDay dinner;
    private MealOfTheDay snacks;
    private FoodCollection collection;
    private Scanner input;

    // EFFECTS: initialize and run the calorie callculator application
    public CalorieCalculator() {
        input = new Scanner(System.in);
        breakfast = new MealOfTheDay("breakfast");
        lunch = new MealOfTheDay("lunch");
        dinner = new MealOfTheDay("dinner");
        snacks = new MealOfTheDay("snacks");
        collection = new FoodCollection();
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
        System.out.println("add: add a new food to a meal");
        System.out.println("remove: remove a food from a meal");
        System.out.println("view: view all food eaten today");
        System.out.println("s: suggest a new meal based on types of food selected");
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
        } else {
            System.out.println("invalid command...");
        }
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
            double height = input.nextDouble();
            user.setHeight(height);
            System.out.println("your height has been updated!");

            System.out.println("what is your weight in kg?");
            double weight = input.nextDouble();
            user.setWeight(weight);
            System.out.println("your weight has been updated!");

            System.out.println("what is your age?");
            int age = input.nextInt();
            user.setAge(age);
            System.out.println("your age has been updated!");
            System.out.println("all information has been updated!");
        }

    }

    // MODIFIES: this
    // EFFECTS: make a new food, add nutrition info, and add it into a meal and the
    // food collection
    public void processFoodAddition() {
        Boolean successMadeNewFood = makeNewFood();
        while (!successMadeNewFood) {
            successMadeNewFood = makeNewFood();
        }

        addNutritionInfo(food);

        Boolean successAddFood = addFoodToMeal(food);
        while (!successAddFood) {
            successAddFood = addFoodToMeal(food);
        }
    }

    // MODIFIES: this
    // EFFECTS: make a new food, return true if the food is successfuly made, 
    // return false if not
    public Boolean makeNewFood() {
        System.out.println("what is the name of this food?");
        String foodName = input.next();
        System.out.println("how much did you eat (in g)?");
        double mass = input.nextDouble();
        System.out.println("this food is a kind of:");
        displayFoodCategories();
        String command = input.next();
        if (command.equals("v")) {
            food = new Food(foodName, mass, "vegetable");
        } else if (command.equals("f")) {
            food = new Food(foodName, mass, "fruit");
        } else if (command.equals("g")) {
            food = new Food(foodName, mass, "grain");
        } else if (command.equals("rm")) {
            food = new Food(foodName, mass, "redMeat");
        } else if (command.equals("wm")) {
            food = new Food(foodName, mass, "whiteMeat");
        } else {
            System.out.println("sorry...this kind of food is not supported");
            return false;
        }
        System.out.println("new food has been made!");
        return true;
    } 


    // MODIFIES: this
    // EFFECTS: add nutrition information to food
    public void addNutritionInfo(Food food) {
        System.out.println("how much calorie does this food have in kcal/100g?");
        double calorie = input.nextDouble();
        food.setCalorie(calorie);
        System.out.println("how much carbohydrate content does this food have in g/100g?");
        double carbo = input.nextDouble();
        food.setCarbohydrate(carbo);
        System.out.println("how much protein content does this food have in g/100g?");
        double protein = input.nextDouble();
        food.setProtein(protein);
        System.out.println("how much fat content does this food have in g/100g?");
        double fat = input.nextDouble();
        food.setFat(fat);
        System.out.println("nutrition information of this food is recorded!");

    }

    // MODIFIES: this
    // EFFECTS: add food to a specified meal and to the food collection, return true if the 
    // food is successfully added, return false if not
    public Boolean addFoodToMeal(Food food) {
        System.out.println("do you want to add this food into:");
        displayMealOptions();
        collection.addFood(food);
        String command = input.next();
        if (command.equals("b")) {
            breakfast.addFood(food);
        } else if (command.equals("l")) {
            lunch.addFood(food);
        } else if (command.equals("d")) {
            dinner.addFood(food);
        } else if (command.equals("s")) {
            snacks.addFood(food);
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
        MealOfTheDay meal = specifyMealToRemoveFood();
        if (meal.isMealEmpty()) {
            System.out.println("there is no food can be removed from " + meal.getType());
            return;
        }

        System.out.println("what is the name of food you want to remove?");
        String foodName = input.next();
        if (meal.removeFoodByName(foodName)) {
            System.out.println("this food has been removed from " + meal.getType());
        } else {
            System.out.println("this food is not in " + meal.getType());
        }
    }

    // EFFECTS: specify a meal to remove a food from
    public MealOfTheDay specifyMealToRemoveFood() {
        MealOfTheDay meal = null;
        System.out.println("which meal do you want to remove a food from?");
        displayMealOptions();
        while (true) {
            String command = input.next();
            if (command.equals("b")) {
                meal = breakfast;
                break;
            } else if (command.equals("l")) {
                meal = lunch;
                break;
            } else if (command.equals("d")) {
                meal = dinner;
                break;
            } else if (command.equals("s")) {
                meal = snacks;
                break;
            } else {
                System.out.println("please specify which meal you want to remove a food");
            }
        } 
        return meal;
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

    // REQUIRES: the number of food wanted in each category 
    // can not exceed the number of currently available food
    // EFFECTS: generate a combination of food given number of food wanted in each cateory
    public void generateSuggestion() {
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
