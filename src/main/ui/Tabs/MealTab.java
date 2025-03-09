package ui.Tabs;

import ui.CalorieCalculatorGUI;

// Represent the tab for a meal in general
public abstract class MealTab extends Tab {

    // REQUIRES: CalorieCalculator controller that holds this tab
    public MealTab(CalorieCalculatorGUI controller) {

    }

    // MODIFIES: this
    // EFFECTS: add Add button that will direct user to make and add a new food in meal when clicked
    private void placeAddButton() {

    }

    // MODIFIES: this
    // EFFECTS: add Remove button that removes selected food from meal when clicked
    private void placeRemoveButton() {

    }
}
