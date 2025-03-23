package ui.tabs.additional;

import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;

import model.Food;

// represent the panel in meal tab that displays information about the food in the meal
public class PanelToDisplayFoodInfo extends JPanel {

    private Food food;
    private JLabel foodName;
    private JLabel foodMass;
    private JLabel foodCalorie;
    private JLabel foodCategory;
    private JLabel foodProtein;
    private JLabel foodCarbo;
    private JLabel foodFat;

    // EFFECTS: create a new panel to display food with name, mass, calorie, category,
    // protein, carbohydrate, fat of the food
    public PanelToDisplayFoodInfo(Food food) {
        this.food = food;
        foodName = new JLabel(food.getName());
        foodMass = new JLabel(String.valueOf(food.getMass()));
        foodCalorie = new JLabel(String.valueOf(food.getCalorie()));
        foodCategory = new JLabel(food.getCategory());
        foodProtein = new JLabel(String.valueOf(food.getProtein()));
        foodCarbo = new JLabel(String.valueOf(food.getCarbohydrate()));
        foodFat = new JLabel(String.valueOf(food.getFat()));
        setLayout(new GridLayout(7, 2));
        displayFoodName();
        displayFoodMass();
        displayFoodCalorie();
        displayFoodCategory();
        displayFoodProtein();
        displayFoodCarbohydrate();
        displayFoodFat();
        setBorder(BorderFactory.createLineBorder(Color.black));
    }

    // MODIFIES: this
    // EFFECTS: add label that displays fat of food
    private void displayFoodFat() {
        add(new JLabel("fat (g/100g): "));
        add(foodFat);
    }

    // MODIFIES: this
    // EFFECTS: add label that displays carbohydrate of food
    private void displayFoodCarbohydrate() {
        add(new JLabel("carbohydrate (g/100g): "));
        add(foodCarbo);
    }

    // MODIFIES: this
    // EFFECTS: add label that displays rpotein of food
    private void displayFoodProtein() {
        add(new JLabel("protein (g/100g): "));
        add(foodProtein);
    }

    // MODIFIES: this
    // EFFECTS: add label that displays category of food
    private void displayFoodCategory() {
        add(new JLabel("category: "));
        add(foodCategory);
    }

    // MODIFIES: this
    // EFFECTS: add label that displays calorie of food
    private void displayFoodCalorie() {
        add(new JLabel("calorie (kcal): "));
        add(foodCalorie);
    }

    // MODIFIES: this
    // EFFECTS: add label that displays mass of food
    private void displayFoodMass() {
        add(new JLabel("mass (g): "));
        add(foodMass);
    }

    // MODIFIES: this
    // EFFECTS: add label that displays name of food
    private void displayFoodName() {
        add(new JLabel("name: "));
        add(foodName);
    }

    public Food getFood() {
        return food;
    }

}
