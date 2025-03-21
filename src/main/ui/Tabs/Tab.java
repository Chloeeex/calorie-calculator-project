package ui.tabs;

import javax.swing.JPanel;

import ui.CalorieCalculatorGUI;

// represent a tab
public abstract class Tab extends JPanel {
    private final CalorieCalculatorGUI controller;

    // REQUIRES: CalorieCalculatorGUI controller that holds this tab
    // EFFECTS: create a new tab with controller
    public Tab(CalorieCalculatorGUI controller) {
        this.controller = controller;
    }

    // EFFECTS: return the CalorieCalculatorGUI controller for this tab
    public CalorieCalculatorGUI getController() {
        return this.controller;
    }
}
