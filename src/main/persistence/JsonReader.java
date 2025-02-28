package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.JSONArray;
import org.json.JSONObject;

import model.CalorieCalculator;
import model.Food;
import model.FoodCollection;
import model.MealOfTheDay;

// based on JsonReader class in JSONSERIALIZATIONDEMO https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git
// represent a reader that reads JSON data of components of the calorie calculator from file
public class JsonReader {
    private String source;

    // EFFECTS: create a new reader that reads from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: read calorie calculator from file and return it,
    // throw IOException if an error occurs reading data from file
    public CalorieCalculator read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parsCalorieCalculator(jsonObject);
    }

    // EFFECTS: read source file as string and return it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parse calorie calculator from JSON object and return it
    private CalorieCalculator parsCalorieCalculator(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        CalorieCalculator cc = new CalorieCalculator(name);
        addUser(cc, jsonObject);
        addBreakfast(cc, jsonObject);
        addLunch(cc, jsonObject);
        addDinner(cc, jsonObject);
        addSnacks(cc, jsonObject);
        addFoodCollectionVege(cc, jsonObject);
        addFoodCollectionFruit(cc, jsonObject);
        addFoodCollectionGrain(cc, jsonObject);
        addFoodCollectionRedMeat(cc, jsonObject);
        addFoodCollectionWhiteMeat(cc, jsonObject);
        return cc;
    }


    // EFFECTS: parse food from JSON object and return it
    private Food parseFood(JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        double mass = jsonObject.getDouble("mass");
        String category = jsonObject.getString("category");
        double protein = jsonObject.getDouble("protein");
        double fat = jsonObject.getDouble("fat");
        double carbo = jsonObject.getDouble("carbohydrate");
        double calorie = jsonObject.getDouble("calorie");
        Food food = new Food(name, mass, category);
        food.setCalorie(calorie);
        food.setCarbohydrate(carbo);
        food.setFat(fat);
        food.setProtein(protein);
        return food;
    }

    // MODIFIES: cc
    // EFFECTS: parse food collection of vegetable from JSON object and add it to calorie calculator
    private void addFoodCollectionVege(CalorieCalculator cc, JSONObject jsonObject) {
        JSONObject fc = (JSONObject) jsonObject.get("foodCollection");
        JSONArray vl = fc.getJSONArray("vegeList");
        for (Object f : vl) {
            JSONObject nextFood = (JSONObject) f;
            cc.addFoodToCollection(parseFood(nextFood));
        }
    }

    // MODIFIES: cc
    // EFFECTS: parse food collection of fruit from JSON object and add it to calorie calculator
    private void addFoodCollectionFruit(CalorieCalculator cc, JSONObject jsonObject) {
        JSONObject fc = (JSONObject) jsonObject.get("foodCollection");
        JSONArray fl = fc.getJSONArray("fruitList");
        for (Object f : fl) {
            JSONObject nextFood = (JSONObject) f;
            cc.addFoodToCollection(parseFood(nextFood));
        }
    }

    // MODIFIES: cc
    // EFFECTS: parse food collection of grain from JSON object and add it to calorie calculator
    private void addFoodCollectionGrain(CalorieCalculator cc, JSONObject jsonObject) {
        JSONObject fc = (JSONObject) jsonObject.get("foodCollection");
        JSONArray gl = fc.getJSONArray("grainList");
        for (Object f : gl) {
            JSONObject nextFood = (JSONObject) f;
            cc.addFoodToCollection(parseFood(nextFood));
        }
    }

    // MODIFIES: cc
    // EFFECTS: parse food collection of red meat from JSON object and add it to calorie calculator
    private void addFoodCollectionRedMeat(CalorieCalculator cc, JSONObject jsonObject) {
        JSONObject fc = (JSONObject) jsonObject.get("foodCollection");
        JSONArray rml = fc.getJSONArray("redMeatList");
        for (Object f : rml) {
            JSONObject nextFood = (JSONObject) f;
            cc.addFoodToCollection(parseFood(nextFood));
        }
    }

    // MODIFIES: cc
    // EFFECTS: parse food collection of red meat from JSON object and add it to calorie calculator
    private void addFoodCollectionWhiteMeat(CalorieCalculator cc, JSONObject jsonObject) {
        JSONObject fc = (JSONObject) jsonObject.get("foodCollection");
        JSONArray wml = fc.getJSONArray("whiteMeatList");
        for (Object f : wml) {
            JSONObject nextFood = (JSONObject) f;
            cc.addFoodToCollection(parseFood(nextFood));
        }
    }

    // MODIFIES: cc
    // EFFECTS: parse breakfast from JSON object and add them to calorie calculator 
    private void addBreakfast(CalorieCalculator cc, JSONObject jsonObject) {
        JSONObject breakfast = (JSONObject) jsonObject.get("breakfast");
        JSONArray bfl = breakfast.getJSONArray("foodList");
        for (Object f : bfl) {
            JSONObject nextFood = (JSONObject) f;
            cc.addFoodTo(parseFood(nextFood), "breakfast");
        }
    }

    // MODIFIES: cc
    // EFFECTS: parse lunch from JSON object and add them to calorie calculator 
    private void addLunch(CalorieCalculator cc, JSONObject jsonObject) {
        JSONObject lunch = (JSONObject) jsonObject.get("lunch");
        JSONArray lfl = lunch.getJSONArray("foodList");
        for (Object f : lfl) {
            JSONObject nextFood = (JSONObject) f;
            cc.addFoodTo(parseFood(nextFood), "lunch");
        }
    }

    // MODIFIES: cc
    // EFFECTS: parse dinner from JSON object and add them to calorie calculator 
    private void addDinner(CalorieCalculator cc, JSONObject jsonObject) {
        JSONObject dinner = (JSONObject) jsonObject.get("dinner");
        JSONArray dfl = dinner.getJSONArray("foodList");
        for (Object f : dfl) {
            JSONObject nextFood = (JSONObject) f;
            cc.addFoodTo(parseFood(nextFood), "dinner");
        }
    }

    // MODIFIES: cc
    // EFFECTS: parse lunch from JSON object and add them to calorie calculator 
    private void addSnacks(CalorieCalculator cc, JSONObject jsonObject) {
        JSONObject snacks = (JSONObject) jsonObject.get("snacks");
        JSONArray sfl = snacks.getJSONArray("foodList");
        for (Object f : sfl) {
            JSONObject nextFood = (JSONObject) f;
            cc.addFoodTo(parseFood(nextFood), "snacks");
        }
    }

    // MODIFIES: cc
    // EFFECTS: parse user from JSON object and add it to calorie calculator
    private void addUser(CalorieCalculator cc, JSONObject jsonObject) {
        JSONObject u = (JSONObject) jsonObject.optJSONObject("user");
        if (u != null) {
        String name = u.getString("name");
        cc.register(name);
        double height = u.getDouble("height");
        double weight = u.getDouble("weight");
        int age = u.getInt("age");
        cc.updateUserInfo(height, weight, age);
        }
    }

}
