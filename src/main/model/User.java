package model;

import org.json.JSONObject;

import persistence.Writable;

// Represent a user with name, weight(kg), height(cm), and age
public class User implements Writable {

    private String name;
    private double weight;
    private double height;
    private int age;

    // EFFECTS: create a new user with a name,
    // and weight, height, and age being null
    public User(String name) {
        this.name = name;
        weight = 0.0;
        height = 0.0;
        age = 0;

    }

    // MODIFIES: this
    // EFFECTS: set weight of this user
    public void setWeight(double weight) {
        this.weight = weight;
    }

    // MODIFIES: this
    // EFFECTS: set height of this user
    public void setHeight(double height) {
        this.height = height;
    }

    // MODIFIES: this
    // EFFECTS: set age of this user
    public void setAge(int age) {
        this.age = age;
    }

    // EFFECTS: return true if this and user is the same
    public Boolean compareUsers(User user) {
        return this.name.equals(user.getName())
                && this.weight == user.getWeight()
                && this.height == user.getHeight()
                && this.age == user.getAge();
    }

    // getters
    public double getWeight() {
        return weight;
    }

    public int getAge() {
        return age;
    }

    public double getHeight() {
        return height;
    }

    public String getName() {
        return name;
    }

    // EFFECTS: return this as a JSON object
    @Override
    public JSONObject toJson() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("name", name);
        jsonObject.put("height", height);
        jsonObject.put("weight", weight);
        jsonObject.put("age", age);
        return jsonObject;
    }

}
