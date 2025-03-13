package ui.Tabs;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionListener;

import model.Food;
import model.MealOfTheDay;
import ui.CalorieCalculatorGUI;
import ui.Tabs.AdditionalComponents.PanelToPutFoodInfo;

// TODO: add reference to ListDemo

// Represent the tab for a meal in general
public abstract class MealTab extends Tab 
                              implements ListSelectionListener {
    private String meal;
    private JList listOfFood;
    private DefaultListModel listModel;
    private PanelToPutFoodInfo infoPanel;

    private static final String addString = "Add";
    private static final String removeString = "Remove";

    // REQUIRES: CalorieCalculator controller that holds this tab
    // EFFECTS: make general page for meal that displays all foods added, plus add and remove button
    public MealTab(CalorieCalculatorGUI controller, String meal) {
        super(controller);
        this.meal = meal;
        infoPanel = new PanelToPutFoodInfo();

        setLayout(new BorderLayout());

        listModel = new DefaultListModel(); //empty list for food

        //create the list
        listOfFood = new JList(listModel);
        //so user can only select one item at a time
        listOfFood.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        //so this meal tab will do event handling when item of the list is selected
        listOfFood.addListSelectionListener(this);
        listOfFood.setVisibleRowCount(20);
        JScrollPane listJScrollPane = new JScrollPane(listOfFood);

        JButton addButton = new JButton(addString);

    }

    // MODIFIES: this
    // EFFECTS: add Add button that will direct user to make and add a new food in meal when clicked
    private void placeAddButton() {

    }

    // MODIFIES: this
    // EFFECTS: add Remove button that removes selected food from meal when clicked
    private void placeRemoveButton() {

    }

    // MODIFIES: this
    // EFFECTS: show a dialog with spaces to type info for making a new food,
    // add food to meal
    private void addFood(String meal) {
        int result = JOptionPane.showConfirmDialog(this.getController(), infoPanel, "Enter New Food Info", 
                                                   JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_CANCEL_OPTION) {
            String name = infoPanel.getNameField().getText();
            Double mass = Double.parseDouble(infoPanel.getMassField().getText());
            String category = infoPanel.getCategoryList().getSelectedItem().toString();
            Double calorie = Double.parseDouble(infoPanel.getCalorieField().getText());
            Double carbo = Double.parseDouble(infoPanel.getCarbohydrateField().getText());
            Double protein  = Double.parseDouble(infoPanel.getProteinField().getText());
            Double fat = Double.parseDouble(infoPanel.getFatField().getText());
            Food food = new Food(name, mass, category);
            getController().getCalorieCalculator().addNutritionInfo(food, fat, protein, carbo, calorie);
            getController().getCalorieCalculator().addFoodTo(food, meal);
            listModel.addElement(food);
        }
    }

    // EFFECTS: make the panel for putting food info and return it
    private JPanel setPanelForInputFoodInfo() {
        JPanel foodInfoInput = new JPanel(new GridLayout(7, 2));
        JLabel inputName = new JLabel("Name:");
        JTextField nameField = new JTextField();
        foodInfoInput.add(inputName);
        foodInfoInput.add(nameField);
        JLabel inputCategory = new JLabel("Category: ");
        String[] categoryStrings = {"vegetable", "fruit", "grain", "redMeat", "whiteMeat"};
        JComboBox<String> categoryList = new JComboBox<>(categoryStrings);
        foodInfoInput.add(inputCategory);
        foodInfoInput.add(categoryList);
        JLabel inputMass = new JLabel("Mass(g): ");
        JTextField massField = new JTextField();
        foodInfoInput.add(inputMass);
        foodInfoInput.add(massField);
        JLabel inputCalorie = new JLabel("Calorie(kcal/100g):");
        JTextField calorieField = new JTextField();
        foodInfoInput.add(inputCalorie);
        foodInfoInput.add(calorieField);
        JLabel inputCarbohydrate = new JLabel("Carbohydrate(g/100g):");
        JTextField carbohydrateField = new JTextField();
        foodInfoInput.add(inputCarbohydrate);
        foodInfoInput.add(carbohydrateField);
        JLabel inputProtein = new JLabel("Protein(g/100g):");
        JTextField proteinField = new JTextField();
        foodInfoInput.add(inputProtein);
        foodInfoInput.add(proteinField);
        JLabel inputFat = new JLabel("Fat(g/100g):");
        JTextField fatField = new JTextField();
        foodInfoInput.add(inputFat);
        foodInfoInput.add(fatField);
        return foodInfoInput;
    }

    class AddListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            addFood(meal);
        }

    }

    class RemovedListener implements ActionListener {

    }
}
