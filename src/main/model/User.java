package model;

// Represent a user with name, id, weight(kg), height(cm), and age
public class User {

    private String name;
    private int id;
    private double weight;
    private double height;
    private int age;

    // EFFECTS: create a new user with a name and an id, 
    // and weight, height, and age being null
    public User(String name, int id) {
        this.name = name;
        this.id = id;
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

    public int getID() {
        return id;
    }

}
