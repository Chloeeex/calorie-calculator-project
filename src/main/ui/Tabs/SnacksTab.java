package ui.tabs;

import ui.CalorieCalculatorGUI;

// the tab that displays all food added to snacks and allow addition and removel of a food from snacks
public class SnacksTab extends MealTab {

    // REQUIRES: CalorieCalculatorGUI controller that holds this tab
    // EFFECTS: create a new snacks tab with a controller and meal
    public SnacksTab(CalorieCalculatorGUI controller, String meal) {
        super(controller, meal);
    }
}
