package ui;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.WindowConstants;

import model.CalorieCalculator;
import model.Food;
import ui.Tabs.BreakfastTab;
import ui.Tabs.CollectionTab;
import ui.Tabs.DinnerTab;
import ui.Tabs.HomeTab;
import ui.Tabs.LunchTab;
import ui.Tabs.MealTab;
import ui.Tabs.SnacksTab;
import ui.Tabs.AdditionalComponents.PanelToDisplayFoodInfo;

// based on SmartHome
// TODO: add reference to SmartHome

// graphical user interface of the Calorie Calculator
public class CalorieCalculatorGUI extends JFrame {
    public static final int HOME_TAB_INDEX = 0;
    public static final int BREAKFAST_TAB_INDEX = 1;
    public static final int LUNCH_TAB_INDEX = 2;
    public static final int DINNER_TAB_INDEX = 3;
    public static final int SNACKS_TAB_INDEX = 4;
    public static final int COLLECTION_TAB_INDEX = 5;

    public static final int WIDTH = 600;
    public static final int HEIGHT = 400;
    private sideBar sidebar;
    private CalorieCalculator calorieCalculator;

    public static void main(String[] args) {
        new CalorieCalculatorGUI();
    }

    // MODIFIES: this
    // EFFECTS: create CalorieCalculatorGUI, display the home page and tabs
    private CalorieCalculatorGUI() {
        super("Calorie Calculator");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        calorieCalculator = new CalorieCalculator("name");

        sidebar = new sideBar(this);
        sidebar.setTabPlacement(JTabbedPane.LEFT);

        add(sidebar);

        setVisible(true);
    }

    // EFFECTS: return the CalorieCalculator object controlled by this 
    public CalorieCalculator getCalorieCalculator() {
        return calorieCalculator;
    }

    // // MODIFIES: this
    // // EFFECTS: add home tab, breakfast tab, lunch tab, dinner tab, snacks tab,
    // // user tab, and collection tab to this
    // private void loadTabs() {
    //     JPanel homeTab = new HomeTab(this);
    //     JPanel breakfastTab = new BreakfastTab(this, "breakfast");
    //     JPanel lunchTab = new LunchTab(this, "lunch");
    //     JPanel dinnerTab = new DinnerTab(this, "dinner");
    //     JPanel snacksTab = new SnacksTab(this, "snacks");
    //     JPanel collectionTab = new CollectionTab(this);

    //     sidebar.add(homeTab);
    //     sidebar.setTitleAt(HOME_TAB_INDEX, "Home");
    //     sidebar.add(breakfastTab);
    //     sidebar.setTitleAt(BREAKFAST_TAB_INDEX, "Breakfast");
    //     sidebar.add(lunchTab);
    //     sidebar.setTitleAt(LUNCH_TAB_INDEX, "Lunch");
    //     sidebar.add(dinnerTab);
    //     sidebar.setTitleAt(DINNER_TAB_INDEX, "Dinner");
    //     sidebar.add(snacksTab);
    //     sidebar.setTitleAt(SNACKS_TAB_INDEX, "Snacks");
    //     sidebar.add(collectionTab);
    //     sidebar.setTitleAt(COLLECTION_TAB_INDEX, "Collection");
    // }

    // EFFECTS: return sidebar of this 
    public JTabbedPane getTabbedPane() {
        return sidebar;
    }

    // MODIFIES: this
    // EFFECTS: display the calorie calculator in this GUI
    public void displayCalculator(CalorieCalculator cc) {
        for (Food f : cc.getBreakfast().getFoodList()) {
            sidebar.getBreakfastTab().getListModel().addElement(new PanelToDisplayFoodInfo(f));
        }
        for (Food f : cc.getLunch().getFoodList()) {
            sidebar.getLunchTab().getListModel().addElement(new PanelToDisplayFoodInfo(f));
        }
        for (Food f : cc.getDinner().getFoodList()) {
            sidebar.getDinnerTab().getListModel().addElement(new PanelToDisplayFoodInfo(f));
        }
        for (Food f : cc.getSnacks().getFoodList()) {
            sidebar.getSnacksTab().getListModel().addElement(new PanelToDisplayFoodInfo(f));
        }
    }
}
