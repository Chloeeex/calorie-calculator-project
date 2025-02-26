package persistence;

import java.io.IOException;

import org.json.JSONArray;
import org.json.JSONObject;

import model.CalorieCalculator;
import model.Food;
import model.FoodCollection;
import model.MealOfTheDay;

// represent a reader that reads JSON data of components of the calorie calculator from file
public class JsonReader {

    // EFFECTS: create a new reader that reads from source file
    public JsonReader(String file) {

    }

    // EFFECTS: read calorie calculator from file and return it,
    // throw IOException if an error occurs reading data from file
    public CalorieCalculator read() throws IOException {
        return null;
    }

    // EFFECTS: read source file as string and return it
    private String readFile(String file) throws IOException {
        return null;
    }

    // EFFECTS: parse calorie calculator from JSON object and return it
    private CalorieCalculator parsCalorieCalculator(JSONObject jsonObject) {
        return null;
    }


    // EFFECTS: parse food from JSON object and return it
    private Food parseFood(JSONObject jsonObject) {
        return null;
    }

    // MODIFIES: cc
    // EFFECTS: parse food collection from JSON object and add it to calorie calculator
    private void addFoodCollection(CalorieCalculator cc, JSONObject jsonObject) {
        
    }

    // MODIFIES: cc
    // EFFECTS: parse meals from JSON object and add them to calorie calculator 
    private void addMeals(CalorieCalculator cc, JSONObject jsonObject) {
    }

    // MODIFIES: cc
    // EFFECTS: parse user from JSON object and add it to calorie calculator
    private void addUser(CalorieCalculator cc, JSONObject jsonObject) {

    }

}
