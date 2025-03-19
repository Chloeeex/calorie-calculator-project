package ui.Tabs.AdditionalComponents;

import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.Border;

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

    // create a new panel to display food with name, mass, calorie, category, protein, carbohydrate, fat of the food
    public PanelToDisplayFoodInfo (Food food) {
        this.food = food;
        foodName = new JLabel(food.getName());
        foodMass = new JLabel(String.valueOf(food.getMass()));
        foodCalorie = new JLabel(String.valueOf(food.getCalorie()));
        foodCategory = new JLabel(food.getCategory());
        foodProtein = new JLabel(String.valueOf(food.getProtein()));
        foodCarbo = new JLabel(String.valueOf(food.getCarbohydrate()));
        foodFat = new JLabel(String.valueOf(food.getFat()));
        setLayout(new GridLayout(7, 2));
        add(new JLabel("name: "));
        add(foodName);
        add(new JLabel("mass (g): "));
        add(foodMass);
        add(new JLabel("calorie (kcal): "));
        add(foodCalorie);
        add(new JLabel("category: "));
        add(foodCategory);
        add(new JLabel("protein (g/100g): "));
        add(foodProtein);
        add(new JLabel("carbohydrate (g/100g): "));
        add(foodCarbo);
        add(new JLabel("fat (g/100g): "));
        add(foodFat);
        setBorder(BorderFactory.createLineBorder(Color.black));
    }

    public Food getFood() {
        return food;
    }

    
}
