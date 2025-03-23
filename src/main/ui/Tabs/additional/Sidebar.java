package ui.tabs.additional;

import javax.swing.JPanel;
import javax.swing.JTabbedPane;

import ui.tabs.MealTab;
import ui.CalorieCalculatorGUI;
import ui.tabs.BreakfastTab;
import ui.tabs.CollectionTab;
import ui.tabs.DinnerTab;
import ui.tabs.HomeTab;
import ui.tabs.LunchTab;
import ui.tabs.SnacksTab;
import ui.tabs.Tab;
import ui.tabs.UserTab;

// represent the sidebar of the calorie calculator GUI which contains home tab,
// breakfast tab, lunch tab, dinner tab, snacks tab, user tab, and collection tab
public class Sidebar extends JTabbedPane {
    public static final int HOME_TAB_INDEX = 0;
    public static final int BREAKFAST_TAB_INDEX = 1;
    public static final int LUNCH_TAB_INDEX = 2;
    public static final int DINNER_TAB_INDEX = 3;
    public static final int SNACKS_TAB_INDEX = 4;
    public static final int USER_TAB_INDEX = 5;
    public static final int COLLECTION_TAB_INDEX = 6;

    private Tab homeTab;
    private MealTab breakfastTab;
    private MealTab lunchTab;
    private MealTab dinnerTab;
    private MealTab snacksTab;
    private Tab userTab;
    private Tab collectionTab;
    private CalorieCalculatorGUI controller;
    
    // REQUIRES: CalorieCalculatorGUI controller that holds this
    // EFFECTS: create a new sidebar with controller
    public Sidebar(CalorieCalculatorGUI controller) {
        this.controller = controller;
        homeTab = new HomeTab(controller);
        breakfastTab = new BreakfastTab(controller, "breakfast");
        lunchTab = new LunchTab(controller, "lunch");
        dinnerTab = new DinnerTab(controller, "dinner");
        snacksTab = new SnacksTab(controller, "snacks");
        userTab = new UserTab(controller);
        collectionTab = new CollectionTab(controller);

        this.add(homeTab);
        this.setTitleAt(HOME_TAB_INDEX, "Home");
        this.add(breakfastTab);
        this.setTitleAt(BREAKFAST_TAB_INDEX, "Breakfast");
        this.add(lunchTab);
        this.setTitleAt(LUNCH_TAB_INDEX, "Lunch");
        this.add(dinnerTab);
        this.setTitleAt(DINNER_TAB_INDEX, "Dinner");
        this.add(snacksTab);
        this.setTitleAt(SNACKS_TAB_INDEX, "Snacks");
        this.add(userTab);
        this.setTitleAt(USER_TAB_INDEX, "User");
        this.add(collectionTab);
        this.setTitleAt(COLLECTION_TAB_INDEX, "Collection");
    }

    public JPanel getHomeTab() {
        return homeTab;
    }

    public MealTab getBreakfastTab() {
        return breakfastTab;
    }

    public MealTab getLunchTab() {
        return lunchTab;
    }

    public MealTab getDinnerTab() {
        return dinnerTab;
    }

    public MealTab getSnacksTab() {
        return snacksTab;
    }

    public JPanel getCollectionTab() {
        return collectionTab;
    }

    public CalorieCalculatorGUI getController() {
        return controller;
    }

}
