package ui.Tabs;

import javax.swing.JPanel;

import ui.CalorieCalculatorGUI;

// represent a tab
public abstract class Tab extends JPanel {

    // REQUIRES: CalorieCalculatorGUI controller that holds this tab
    public Tab(CalorieCalculatorGUI controller) {

    }

    // EFFECTS: return the CalorieCalculatorGUI controller for this tab
    public CalorieCalculatorGUI getController() {
        return null;
    }
}
