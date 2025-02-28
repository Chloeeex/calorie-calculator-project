package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// Represent a list of food consumed a meal, with a type (breakfast, lunch, dinner, snacks)
public class MealOfTheDay implements Writable {
    private String type;
    private List<Food> foodList;

    // EFFECTS: create a new meal with a type (one of breakfast, lunch, dinner, snacks) and
    // an empty food list
    public MealOfTheDay(String type) {
        this.type = type;
        foodList = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: add the food into this meal, 
    // if food is already in this meal, do nothing
    public void addFood(Food food) {
        if (!foodList.contains(food)) {
            foodList.add(food);
        }

    }

    // MODIFIES: this
    // EFFECTS: remove a food from this meal, if food is
    // not in this meal, do nothing
    public void removeFood(Food food) {
        if (foodList.contains(food)) {
            foodList.remove(food);
        }
    }

    // MODIFIES: this
    // EFFECTS: remove food that has name foodName from this meal and retun true,
    // if food is not in this meal, do nothing and return false
    public Boolean removeFoodByName(String foodName) {
        Food food = null;
        for (Food f : foodList) {
            String fname = f.getName();
            if (fname.equals(foodName)) {
                food = f;
            }
        }
        if (food == null) {
            return false;
        } else {
            foodList.remove(food);
            return true;
        }
    }

    // EFFECTS: return true if this meal has no food in it
    public Boolean isMealEmpty() {
        return foodList.isEmpty();
    }

    // EFFECTS: return true if this is same as meal
    public Boolean compareMeals(MealOfTheDay meal) {
        return this.type.equals(meal.getType()) &&
               compareFoodLists(foodList, meal.getFoodList());
    }

    // EFFECTS: return true if fl1 and fl2 are the same
    public Boolean compareFoodLists(List<Food> fl1, List<Food> fl2) {
        if (fl1.size() == fl2.size()) {
            if (fl1.isEmpty() && fl2.isEmpty()) {
                return true;
            }
            for (int index = 0; index <= fl1.size()-1; index++) {
                if (!fl1.get(index).compareFood(fl2.get(index))) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    // EFFECTS: calculate total calories intake of this meal (in kcal)
    public double calculateCalories() {
        double totalCalories = 0;
        for (Food f : foodList) {
            double massIn100g = f.getMass() / 100;
            totalCalories += f.getCalorie() * massIn100g;
        }
        return totalCalories;
    }

    // getters
    public String getType() {
        return this.type;
    }

    public List<Food> getFoodList() {
        return this.foodList;
    }

    // EFFECTS: return list of names of all food in this meal
    public List<String> getFoodNameList() {
        List<String> foodNameList = new ArrayList<>();
        for (Food f : foodList) {
            foodNameList.add(f.getName());
        }
        return foodNameList;
    }

    @Override
    public JSONObject toJson() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("type", type);
        jsonObject.put("foodList", foodsToJson());
        return jsonObject;
    }
 
    // based on thingiesToJson method in WorkRoom class
    //  in JSONSERIALIZATIONDEMO https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git
    // EFFECTS: return foods in this meal as a JSON array
    public JSONArray foodsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Food f : foodList) {
            jsonArray.put(f.toJson());
        }

        return jsonArray;
    }
}
