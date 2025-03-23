package ui.tabs;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BoxLayout;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.ListCellRenderer;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import model.Food;
import ui.CalorieCalculatorGUI;
import ui.tabs.additional.PanelToDisplayFilteredFood;
import ui.tabs.additional.PanelToDisplayFoodInfo;
import ui.tabs.additional.PanelToPutFoodInfo;
import ui.tabs.additional.PopUpImage;

// based on ListDemo, ComboBoxDemo, and DialogDemo: https://docs.oracle.com/javase/tutorial/uiswing/examples/components/index.html#table
// Represent a meal tab that has add and remove buttons, and it displays all foods added to the meal
public abstract class MealTab extends Tab implements ListSelectionListener {
    private String meal;
    private JList<PanelToDisplayFoodInfo> listOfFood;
    private DefaultListModel<PanelToDisplayFoodInfo> listModel;
    private PanelToPutFoodInfo infoPanel;

    private static final String addString = "Add";
    private static final String removeString = "Remove";
    private static final String filterString = "Filter";
    private JButton removeButton;

    // REQUIRES: CalorieCalculator controller that holds this tab
    // EFFECTS: make a new meal tab with controller and meal
    public MealTab(CalorieCalculatorGUI controller, String meal) {
        super(controller);
        this.meal = meal;
        setLayout(new BorderLayout());
        listModel = new DefaultListModel<>(); // empty list for food
        listOfFood = new JList<>(listModel); // create the list
        listOfFood.setCellRenderer(new ListCellRenderer<PanelToDisplayFoodInfo>() {
            @Override
            public Component getListCellRendererComponent(JList<? extends PanelToDisplayFoodInfo> list,
                    PanelToDisplayFoodInfo value, int index, boolean isSelected, boolean cellHasFocus) {
                if (isSelected) {
                    value.setBackground(Color.LIGHT_GRAY);
                } else {
                    value.setBackground(Color.WHITE);
                }
                return value;
            }
        });
        listOfFood.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // so user can only select one item at a time
        listOfFood.addListSelectionListener(this); // so this meal tab will do event handling when item 
                                                   // of the list is selected
        listOfFood.setVisibleRowCount(20);
        JScrollPane listJScrollPane = new JScrollPane(listOfFood);
        add(listJScrollPane, BorderLayout.CENTER);
        placeButtons();
    }

    // MODIFIES: this
    // EFFECTS: place Add button and remove button on this
    private void placeButtons() {
        JButton addButton = new JButton(addString);
        addButton.addActionListener(new AddListener());
        removeButton = new JButton(removeString);
        removeButton.addActionListener(new RemoveListener());
        removeButton.setEnabled(false);
        JButton filterButton = new JButton(filterString);
        filterButton.addActionListener(new FilterListener());

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.LINE_AXIS));
        buttonPanel.add(addButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(filterButton);

        this.add(buttonPanel, BorderLayout.PAGE_END);
    }

    // MODIFIES: this
    // EFFECTS: show a dialog with spaces to type info for making a new food,
    // add the food created to meal
    private void addFood(String meal) {
        infoPanel = new PanelToPutFoodInfo();
        int result = JOptionPane.showConfirmDialog(this.getController(), infoPanel, "Enter New Food Info",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            String name = infoPanel.getNameField().getText();
            Double mass = Double.parseDouble(infoPanel.getMassField().getText());
            String category = infoPanel.getCategoryList().getSelectedItem().toString();
            Double calorie = Double.parseDouble(infoPanel.getCalorieField().getText());
            Double carbo = Double.parseDouble(infoPanel.getCarbohydrateField().getText());
            Double protein = Double.parseDouble(infoPanel.getProteinField().getText());
            Double fat = Double.parseDouble(infoPanel.getFatField().getText());
            Food food = new Food(name, mass, category);
            getController().getCalorieCalculator().addNutritionInfo(food, fat, protein, carbo, calorie);
            getController().getCalorieCalculator().addFoodTo(food, meal);
            listModel.addElement(new PanelToDisplayFoodInfo(food));
            popImage();
        }
    }

    // EFFECTS: display food in meal with category of foodCategory
    private void filterFood(String meal, String foodCategory) {
        PanelToDisplayFilteredFood panelFilteredFood = new PanelToDisplayFilteredFood();
        for (Food f : getController().getCalorieCalculator().getMeal(meal).getFoodList()) {
            if (f.getCategory().equals(foodCategory)) {
                panelFilteredFood.addNewElement(f);
            }
        }
        JOptionPane.showOptionDialog(this, panelFilteredFood, "Food in " + meal + " that is " + foodCategory, JOptionPane.DEFAULT_OPTION,
        JOptionPane.PLAIN_MESSAGE, null, null, null);
    }

    // MODIFIES: this
    // EFFECTS: pop up the image
    private void popImage() {
        new PopUpImage(this);
    }

    class AddListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            addFood(meal);
        }

    }

    class RemoveListener implements ActionListener {
        
        // EFFECTS: if a food is selected, remove selected food from this meal
        @Override
        public void actionPerformed(ActionEvent e) {
            PanelToDisplayFoodInfo selectedPanel = listOfFood.getSelectedValue();
            Food food = listOfFood.getSelectedValue().getFood();
            listModel.removeElement(selectedPanel);
            getController().getCalorieCalculator().removeFoodFrom(food, meal);

            int size = listModel.getSize();
            if (size == 0) {
                removeButton.setEnabled(false);
            }
        }
    }

    class FilterListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String[] categoryOptions = { "vegetable", "fruit", "grain", "redMeat", "whiteMeat" };
            String selectedOption = (String)JOptionPane.showInputDialog(null, "What category of food do you want to check?", "Filter Food", JOptionPane.PLAIN_MESSAGE, null, categoryOptions, "vegetable");
            if (!selectedOption.equals(null)) {
                filterFood(meal, selectedOption);
            } else {
                return;
            }
        }

    }

    // MODIFIES: this
    // EFFECTS: enable the remove button when a food is selected,
    // otherwise diable the remove button
    @Override
    public void valueChanged(ListSelectionEvent e) {
        if (e.getValueIsAdjusting() == false) {
            if (listOfFood.getSelectedIndex() == -1) {
                removeButton.setEnabled(false);
            }
        } else {
            removeButton.setEnabled(true);
        }
    }

    public DefaultListModel<PanelToDisplayFoodInfo> getListModel() {
        return listModel;
    }

}
