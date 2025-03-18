package ui.Tabs.AdditionalComponents;

import java.awt.GridLayout;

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

    // create a new panel to display food with name, mass, calorie, category, protein, carbohydrate, fat of the food
    public PanelToDisplayFoodInfo (Food food) {
        setLayout(new GridLayout(7, 2));
    }
}
