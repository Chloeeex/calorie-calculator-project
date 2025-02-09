package model;

// Represent a food with name, mass(g), protein content(g/100g), fat content(g/100g), 
// carbohydrate content(g/100g), calorie(kcal), and category
public class Food {
    String name;
    double mass;
    double protein;
    double fat;
    double carbohydrate;
    double calorie;
    String category;

    // EFFECTS: create a new food with a name, mass, and calorie
    // with protein content, fat content, carbohydrate content, and
    // category being empty
    public Food(String name, double mass, double calorie) {
        this.name = name;
        this.mass = mass;
        this.protein = 0;
        this.fat = 0;
        this.carbohydrate = 0;
        this.calorie = calorie;
        this.category = null;
    }

    // MODIFIES: this
    // EFFECTS: add protein content to this food
    public void setProtein(double amount) {
        this.protein = amount;

    }

    // MODIFIES: this
    // EFFECTS: add fat content to this food
    public void setFat(double amount) {
        this.fat = amount;

    }

    // MODIFIES: this
    // EFFECTS: add carbohydrate content to this food
    public void setCarbohydrate(double amount) {
        this.carbohydrate = amount;

    }


    // MODIFIES: this
    // EFFECTS: classify this food into a category
    public void setCategory(String category) {
        this.category = category;

    }

    // getters
    public String getName() {
        return this.name;
    }

    public double getMass() {
        return this.mass;
    }

    public double getProtein() {
        return this.protein;
    }

    public double getFat() {
        return this.fat;
    }

    public double getCarbohydrate() {
        return this.carbohydrate;
    }

    public double getCalorie() {
        return this.calorie;
    }

    public String getCategory() {
        return this.category;
    }

}
