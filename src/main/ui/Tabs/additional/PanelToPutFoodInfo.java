package ui.tabs.additional;

import java.awt.GridLayout;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

// represent the panel which is used to collect user input about a food
public class PanelToPutFoodInfo extends JPanel {
    JTextField nameField;
    JComboBox<String> categoryList;
    JTextField massField;
    JTextField calorieField;
    JTextField carbohydrateField;
    JTextField proteinField;
    JTextField fatField;

    // EFFECTS: construct the panel with labels for instruction and text fields to collect user input
    public PanelToPutFoodInfo() {
        this.setLayout(new GridLayout(7, 2));
        inputFoodName();
        inputCategory();
        inputMass();
        inputCalorie();
        inputCarbohydrate();
        inputProtein();
        inputFat();
    }

    // MODIFIES: this
    // EFFECTS: add text field for user input of food name to this
    private void inputFoodName() {
        JLabel inputName = new JLabel("Name:");
        nameField = new JTextField();
        this.add(inputName);
        this.add(nameField);
    }

    // MODIFIES: this
    // EFFECTS: add text field for user input of food category to this
    private void inputCategory() {
        JLabel inputCategory = new JLabel("Category: ");
        String[] categoryStrings = { "vegetable", "fruit", "grain", "redMeat", "whiteMeat" };
        categoryList = new JComboBox<>(categoryStrings);
        this.add(inputCategory);
        this.add(categoryList);
    }

    // MODIFIES: this
    // EFFECTS: add text field for user input of food mass to this
    private void inputMass() {
        JLabel inputMass = new JLabel("Mass(g): ");
        massField = new JTextField();
        this.add(inputMass);
        this.add(massField);
    }

    // MODIFIES: this
    // EFFECTS: add text field for user input of food calorie to this
    private void inputCalorie() {
        JLabel inputCalorie = new JLabel("Calorie(kcal/100g):");
        calorieField = new JTextField();
        this.add(inputCalorie);
        this.add(calorieField);
    }

    // MODIFIES: this
    // EFFECTS: add text field for user input of food carbohydrate to this
    private void inputCarbohydrate() {
        JLabel inputCarbohydrate = new JLabel("Carbohydrate(g/100g):");
        carbohydrateField = new JTextField();
        this.add(inputCarbohydrate);
        this.add(carbohydrateField);
    }

    // MODIFIES: this
    // EFFECTS: add text field for user input of food protein to this
    private void inputProtein() {
        JLabel inputProtein = new JLabel("Protein(g/100g):");
        proteinField = new JTextField();
        this.add(inputProtein);
        this.add(proteinField);
    }

    // MODIFIES: this
    // EFFECTS: add text field for user input of food fat to this
    private void inputFat() {
        JLabel inputFat = new JLabel("Fat(g/100g):");
        fatField = new JTextField();
        this.add(inputFat);
        this.add(fatField);
    }

    public JTextField getNameField() {
        return nameField;
    }

    public JComboBox<String> getCategoryList() {
        return categoryList;
    }

    public JTextField getMassField() {
        return massField;
    }

    public JTextField getCalorieField() {
        return calorieField;
    }

    public JTextField getCarbohydrateField() {
        return carbohydrateField;
    }

    public JTextField getProteinField() {
        return proteinField;
    }

    public JTextField getFatField() {
        return fatField;
    }
}
