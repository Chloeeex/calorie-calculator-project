package ui.tabs.additional;

import java.awt.GridLayout;

import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

// represent the panel that is in the dialog which pops up when add button is clicked in a meal tab
public class PanelToPutFoodInfo extends JPanel {
    JTextField nameField;
    JComboBox<String> categoryList;
    JTextField massField;
    JTextField calorieField;
    JTextField carbohydrateField;
    JTextField proteinField;
    JTextField fatField;

    // construct the panel to display what information is needed to make a new food
    // and to collect user response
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

    private void inputFoodName() {
        JLabel inputName = new JLabel("Name:");
        nameField = new JTextField();
        this.add(inputName);
        this.add(nameField);
    }

    private void inputCategory() {
        JLabel inputCategory = new JLabel("Category: ");
        String[] categoryStrings = { "vegetable", "fruit", "grain", "redMeat", "whiteMeat" };
        categoryList = new JComboBox<>(categoryStrings);
        this.add(inputCategory);
        this.add(categoryList);
    }

    private void inputMass() {
        JLabel inputMass = new JLabel("Mass(g): ");
        massField = new JTextField();
        this.add(inputMass);
        this.add(massField);
    }

    private void inputCalorie() {
        JLabel inputCalorie = new JLabel("Calorie(kcal/100g):");
        calorieField = new JTextField();
        this.add(inputCalorie);
        this.add(calorieField);
    }

    private void inputCarbohydrate() {
        JLabel inputCarbohydrate = new JLabel("Carbohydrate(g/100g):");
        carbohydrateField = new JTextField();
        this.add(inputCarbohydrate);
        this.add(carbohydrateField);
    }

    private void inputProtein() {
        JLabel inputProtein = new JLabel("Protein(g/100g):");
        proteinField = new JTextField();
        this.add(inputProtein);
        this.add(proteinField);
    }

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
