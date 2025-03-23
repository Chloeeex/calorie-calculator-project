package ui.tabs;

import ui.CalorieCalculatorGUI;

// the tab that displays all food added to breakfast and allow addition and removel of a food from breakfast
public class BreakfastTab extends MealTab {

    // REQUIRES: CalorieCalculatorGUI controller that holds this tab
    // EFFECTS: create a new breakfast tab with a controller and meal
    public BreakfastTab(CalorieCalculatorGUI controller, String meal) {
        super(controller, meal);
    }
}
