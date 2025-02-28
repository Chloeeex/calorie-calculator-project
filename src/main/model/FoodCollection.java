package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// Represent a collection of food, with each food being in specific category
public class FoodCollection implements Writable {
    private List<Food> vegeList;
    private List<Food> fruitList;
    private List<Food> grainList;
    private List<Food> redMeatList;
    private List<Food> whiteMeatList;
    private List<String> vegeNameList;
    private List<String> fruitNameList;
    private List<String> grainNameList;
    private List<String> redMeatNameList;
    private List<String> whiteMeatNameList;

    // EFFECTS: create a new food collection, with empty list of vegetable, fruit,
    // grain, red meat, white meat, and empty list of names of food in each category
    public FoodCollection() {
        vegeList = new ArrayList<>();
        fruitList = new ArrayList<>();
        grainList = new ArrayList<>();
        redMeatList = new ArrayList<>();
        whiteMeatList = new ArrayList<>();
        vegeNameList = new ArrayList<>();
        fruitNameList = new ArrayList<>();
        grainNameList = new ArrayList<>();
        redMeatNameList = new ArrayList<>();
        whiteMeatNameList = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: add food and its name into the food collection, corresponding to the food's
    // category,
    // if food with same name is already in collection, do nothing
    public void addFood(Food food) {
        String category = food.getCategory();
        if (category.equals("vegetable")) {
            addFoodToLists(food, vegeList, vegeNameList);
        } else if (category.equals("fruit")) {
            addFoodToLists(food, fruitList, fruitNameList);
        } else if (category.equals("grain")) {
            addFoodToLists(food, grainList, grainNameList);
        } else if (category.equals("redMeat")) {
            addFoodToLists(food, redMeatList, redMeatNameList);
        } else {
            addFoodToLists(food, whiteMeatList, whiteMeatNameList);
        }
    }

    // MODIFIES: foodList, foodNameList
    // EFFECTS: add food into foodList and name of food into foodNameList, if already in foodList
    // and foodNameList, do nothing
    public void addFoodToLists(Food food, List<Food> foodList, List<String> foodNameList) {
        String foodName = food.getName();
        if (!foodList.contains(food) && !foodNameList.contains(foodName)) {
            foodList.add(food);
            foodNameList.add(foodName);
        }
    }

    // REQUIRES: foodList is not empty
    // MODIFIES: this
    // EFFECTS: add a list of food and their names into this food collection
    public void addFoodList(List<Food> foodList) {
        for (Food f : foodList) {
            this.addFood(f);
        }
    }

    // EFFECTS: return true if there is no food nor food name in this food collection
    public Boolean isFoodCollectionEmpty() {
        if (isThereNoFruit() && isThereNoVege() && isThereNoGrain() && isThereNoRedMeat() && isThereNoWhiteMeat()) {
            return true;
        }
        return false;
    }

    // REQUIRES: if a food is is vegelist its name must be in vege name list
    // EFFECTS: return true if there is no food the vegetable lists
    public Boolean isThereNoVege() {
        if (vegeList.isEmpty()) {
            return true;
        }
        return false;
    }

    // REQUIRES: if a food is is fruitlist its name must be in fruit name list
    // EFFECTS: return true if there is no food nor food name in the fruit lists
    public Boolean isThereNoFruit() {
        if (fruitList.isEmpty()) {
            return true;
        }
        return false;
    }

    // REQUIRES: if a food is in grain list its name must be in grain name list
    // EFFECTS: return true if there is no food nor food name in the grain lists
    public Boolean isThereNoGrain() {
        if (grainList.isEmpty()) {
            return true;
        }
        return false;
    }

    // REQUIRES: if a food is in red meat list its name must be in red meat name list
    // EFFECTS: return true if there is no food nor food name in the red meat lists
    public Boolean isThereNoRedMeat() {
        if (redMeatList.isEmpty()) {
            return true;
        }
        return false;
    }

    // REQUIRES: if a food is in white meat list its name must be in white meat name list
    // EFFECTS: return true if there is no food nor food name in the white meat lists
    public Boolean isThereNoWhiteMeat() {
        if (whiteMeatList.isEmpty()) {
            return true;
        }
        return false;
    }

    // EFFECTS: return true if collection is same as this
    public Boolean compareCollections(FoodCollection collection) {
        return this.compareFoodLists(vegeList, collection.getVegeList()) &&
               this.compareFoodLists(fruitList, collection.getFruitList()) &&
               this.compareFoodLists(grainList, collection.getGrainList()) &&
               this.compareFoodLists(redMeatList, collection.getRedMeatList()) &&
               this.compareFoodLists(whiteMeatList, collection.getWhiteMeatList()) &&
               this.compareNameLists(vegeNameList, collection.getVegeNameList()) &&
               this.compareNameLists(fruitNameList, collection.getFruitNameList()) &&
               this.compareNameLists(grainNameList, collection.getGrainNameList()) &&
               this.compareNameLists(redMeatNameList, collection.getRedMeatNameList()) &&
               this.compareNameLists(whiteMeatNameList, collection.getWhiteMeatNameList());
    }

    // EFFECTS: return true if fl1 and fl2 contain the same food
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

    // EFFECTS: return true if fnl1 and fnl2 contain the same food names
    public Boolean compareNameLists(List<String> fnl1, List<String> fnl2) {
        if (fnl1.size() == fnl2.size()) {
            if (fnl1.isEmpty() && fnl2.isEmpty()) {
                return true;
            }
            for (int index = 0; index <= fnl1.size()-1; index++) {
                if (!fnl1.get(index).equals(fnl2.get(index))) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
    

    // REQUIRES: n <= number of vegetables in this food collection
    // EFFECTS: suggest random n kinds of vegetables from this food collection
    public List<Food> suggestVege(int n) {
        List<Food> vegeSuggestion = new ArrayList<>();
        Collections.shuffle(vegeList);
        if (n != 0) {
            for (int i = 0; i < n; i++) {
                Food f = vegeList.get(i);
                vegeSuggestion.add(f);
            }
        }
        return vegeSuggestion;
    }

    // REQUIRES: n <= number of fruits in this food collection
    // EFFECTS: suggest random n kinds of fruit from this food collection
    public List<Food> suggestFruit(int n) {
        List<Food> fruitSuggestion = new ArrayList<>();
        Collections.shuffle(fruitList);
        if (n != 0) {
            for (int i = 0; i < n; i++) {
                Food f = fruitList.get(i);
                fruitSuggestion.add(f);
            }
        }
        return fruitSuggestion;
    }

    // REQUIRES: n <= number of grain in this food collection
    // EFFECTS: suggest random n kinds of grain from this food collection
    public List<Food> suggestGrain(int n) {
        List<Food> grainSuggestion = new ArrayList<>();
        Collections.shuffle(grainList);
        if (n != 0) {
            for (int i = 0; i < n; i++) {
                Food f = grainList.get(i);
                grainSuggestion.add(f);
            }
        }
        return grainSuggestion;
    }

    // REQUIRES: n <= number of red meat in this food collection
    // EFFECTS: suggest random n kinds of red meat from this food collection
    public List<Food> suggestRedMeat(int n) {
        List<Food> redMeatSuggestion = new ArrayList<>();
        Collections.shuffle(redMeatList);
        if (n != 0) {
            for (int i = 0; i < n; i++) {
                Food f = redMeatList.get(i);
                redMeatSuggestion.add(f);
            }
        }
        return redMeatSuggestion;
    }

    // REQUIRES: n <= number of white meat in this food collection
    // EFFECTS: suggest random n kinds of white meat from this food collection
    public List<Food> suggestWhiteMeat(int n) {
        List<Food> whiteMeatSuggestion = new ArrayList<>();
        Collections.shuffle(whiteMeatList);
        if (n != 0) {
            for (int i = 0; i < n; i++) {
                Food f = whiteMeatList.get(i);
                whiteMeatSuggestion.add(f);
            }
        }
        return whiteMeatSuggestion;
    }

    // REQUIRES: v, f, g, rm, wm <= number of vegetables, fruits, grain, red meat, white meat
    // in this food collection
    // EFFECTS: suggest a combinition with v vegetables, f fruits, g grain,
    // rm red meat, wm white meat, from this food collection
    public FoodCollection suggestCombination(int v, int f, int g, int rm, int wm) {
        FoodCollection combo = new FoodCollection();
        List<Food> vegeSuggestion = this.suggestVege(v);
        List<Food> fruitSuggestion = this.suggestFruit(f);
        List<Food> grainSuggestion = this.suggestGrain(g);
        List<Food> redMeatSuggestion = this.suggestRedMeat(rm);
        List<Food> whiteMeatSuggestion = this.suggestWhiteMeat(wm);
        combo.addFoodList(vegeSuggestion);
        combo.addFoodList(fruitSuggestion);
        combo.addFoodList(grainSuggestion);
        combo.addFoodList(redMeatSuggestion);
        combo.addFoodList(whiteMeatSuggestion);
        return combo;
    }

    // getters
    public List<Food> getVegeList() {
        return vegeList;
    }

    public int getVegeListSize() {
        return vegeList.size();
    }

    public List<Food> getFruitList() {
        return fruitList;
    }

    public int getFruitListSize() {
        return fruitList.size();
    }

    public List<Food> getGrainList() {
        return grainList;
    }

    public int getGrainListSize() {
        return grainList.size();
    }

    public List<Food> getRedMeatList() {
        return redMeatList;
    }

    public int getRedMeatListSize() {
        return redMeatList.size();
    }

    public List<Food> getWhiteMeatList() {
        return whiteMeatList;
    }

    public int getWhiteMeatListSize() {
        return whiteMeatList.size();
    }

    public List<String> getVegeNameList() {
        return vegeNameList;
    }

    public List<String> getFruitNameList() {
        return fruitNameList;
    }

    public List<String> getGrainNameList() {
        return grainNameList;
    }

    public List<String> getRedMeatNameList() {
        return redMeatNameList;
    }

    public List<String> getWhiteMeatNameList() {
        return whiteMeatNameList;
    }


    @Override
    public JSONObject toJson() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("vegeList", foodsToJson(vegeList));
        jsonObject.put("fruitList", foodsToJson(fruitList));
        jsonObject.put("grainList", foodsToJson(grainList));
        jsonObject.put("redMeatList", foodsToJson(redMeatList));
        jsonObject.put("whiteMeatList", foodsToJson(whiteMeatList));
        jsonObject.put("vegeNameList", foodNamesToJson(vegeNameList));
        jsonObject.put("fruitNameList", foodNamesToJson(fruitNameList));
        jsonObject.put("grainNameList", foodNamesToJson(grainNameList));
        jsonObject.put("redMeatNameList", foodNamesToJson(redMeatNameList));
        jsonObject.put("whiteMeatNameList", foodNamesToJson(whiteMeatNameList));
        return jsonObject;
    }

    // based on thingiesToJson method in WorkRoom class
    //  in JSONSERIALIZATIONDEMO https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git
    // EFFECTS: return food that belong to one category in this food collection as a JSON array
    public JSONArray foodsToJson(List<Food> foodList) {
        JSONArray jsonArray = new JSONArray();

        for (Food f : foodList) {
            jsonArray.put(f.toJson());
        }

        return jsonArray;
    }

    // EFFECTS: return food names in one category in this food collection as a JSON array
    public JSONArray foodNamesToJson(List<String> foodNameList) {
        JSONArray jsonArray = new JSONArray();

        for (String s : foodNameList) {
            jsonArray.put(s);
        }

        return jsonArray;
    }

}
