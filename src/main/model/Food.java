package model;

import org.json.JSONObject;

import persistence.Writable;

// Represent a food with name, mass(g), protein content(g/100g), fat content(g/100g), 
// carbohydrate content(g/100g), calorie(kcal/100g), and category
public class Food implements Writable {
    private String name;
    private double mass;
    private double protein;
    private double fat;
    private double carbohydrate;
    private double calorie;
    private String category;

    // EFFECTS: create a new food with a name, mass, and category
    // with protein content, fat content, carbohydrate content, calorie
    // being empty
    public Food(String name, double mass, String category) {
        this.name = name;
        this.mass = mass;
        this.protein = 0;
        this.fat = 0;
        this.carbohydrate = 0;
        this.calorie = 0;
        this.category = category;
    }

    // EFFECTS: create a new food with a name and category for test purpose
    public Food(String name, String category) {
        this.name = name;
        this.mass = 0;
        this.protein = 0;
        this.fat = 0;
        this.carbohydrate = 0;
        this.calorie = 0;
        this.category = category;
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
    // EFFECTS: add calorie of this food in kcal/100g
    public void setCalorie(double calorie) {
        this.calorie = calorie;
    }

    // EFFECTS: return true if this and food is the same
    public Boolean compareFood(Food food) {
        if (food == null) {
            return false;
        }
        return this.getName().equals(food.getName())
                && this.getMass() == food.getMass()
                && this.getCategory().equals(food.getCategory())
                && this.getCalorie() == food.getCalorie()
                && this.getCarbohydrate() == food.getCarbohydrate()
                && this.getFat() == food.getFat()
                && this.getProtein() == food.getProtein();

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

    // EFFECTS: return this as a json object
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("mass", mass);
        json.put("category", category);
        json.put("protein", protein);
        json.put("fat", fat);
        json.put("carbohydrate", carbohydrate);
        json.put("calorie", calorie);
        return json;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        long temp;
        temp = Double.doubleToLongBits(mass);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        temp = Double.doubleToLongBits(protein);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        temp = Double.doubleToLongBits(fat);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        temp = Double.doubleToLongBits(carbohydrate);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        temp = Double.doubleToLongBits(calorie);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        result = prime * result + ((category == null) ? 0 : category.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Food other = (Food) obj;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        if (Double.doubleToLongBits(mass) != Double.doubleToLongBits(other.mass))
            return false;
        if (Double.doubleToLongBits(protein) != Double.doubleToLongBits(other.protein))
            return false;
        if (Double.doubleToLongBits(fat) != Double.doubleToLongBits(other.fat))
            return false;
        if (Double.doubleToLongBits(carbohydrate) != Double.doubleToLongBits(other.carbohydrate))
            return false;
        if (Double.doubleToLongBits(calorie) != Double.doubleToLongBits(other.calorie))
            return false;
        if (category == null) {
            if (other.category != null)
                return false;
        } else if (!category.equals(other.category))
            return false;
        return true;
    }

}
