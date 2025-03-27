package ui;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowListener;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import javax.swing.WindowConstants;

import model.CalorieCalculator;
import model.EventLog;
import model.Event;
import model.Food;
import ui.tabs.additional.PanelToDisplayFoodInfo;
import ui.tabs.additional.Sidebar;


// based on SmartHomeUI, Tab, HomeTab classes in SmartHome: https://github.students.cs.ubc.ca/CPSC210/LongFormProblemStarters
// graphical user interface of the Calorie Calculator
public class CalorieCalculatorGUI extends JFrame implements WindowListener {

    public static final int WIDTH = 600;
    public static final int HEIGHT = 400;
    private Sidebar sidebar;
    private CalorieCalculator calorieCalculator;

    //EFFECTS: open the graphical user interface of the Calorie Calculator
    public static void main(String[] args) {
        new CalorieCalculatorGUI();
    }

    // EFFECTS: create CalorieCalculatorGUI, display the home page and sidebar
    private CalorieCalculatorGUI() {
        super("Calorie Calculator");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        calorieCalculator = new CalorieCalculator("name");

        sidebar = new Sidebar(this);
        sidebar.setTabPlacement(JTabbedPane.LEFT);

        add(sidebar);

        this.addWindowListener(this);
        setVisible(true);
    }

    // EFFECTS: return the CalorieCalculator object controlled by this 
    public CalorieCalculator getCalorieCalculator() {
        return calorieCalculator;
    }

    // EFFECTS: return sidebar of this 
    public Sidebar getTabbedPane() {
        return sidebar;
    }

    // MODIFIES: this
    // EFFECTS: display the calorie calculator in this GUI
    public void displayCalculator() {
        for (Food f : calorieCalculator.getBreakfast().getFoodList()) {
            sidebar.getBreakfastTab().getListModel().addElement(new PanelToDisplayFoodInfo(f));
        }
        for (Food f : calorieCalculator.getLunch().getFoodList()) {
            sidebar.getLunchTab().getListModel().addElement(new PanelToDisplayFoodInfo(f));
        }
        for (Food f : calorieCalculator.getDinner().getFoodList()) {
            sidebar.getDinnerTab().getListModel().addElement(new PanelToDisplayFoodInfo(f));
        }
        for (Food f : calorieCalculator.getSnacks().getFoodList()) {
            sidebar.getSnacksTab().getListModel().addElement(new PanelToDisplayFoodInfo(f));
        }
    }

    // EFFECTS: set calorie calculator of this to cc
    public void setCalorieCalculator(CalorieCalculator cc) {
        this.calorieCalculator = cc;
    }

    @Override
    // EFFECTS: print events logged in console when window is closed
    public void windowClosing(WindowEvent e) {
                for (Event event : EventLog.getInstance()) {
                    System.out.println(event.toString());
                }
    }

    @Override
    public void windowClosed(WindowEvent e) {

    }

    @Override
    public void windowActivated(WindowEvent e) {
        
    }

    @Override
    public void windowDeactivated(WindowEvent e) {
        
    }

    @Override
    public void windowOpened(WindowEvent e) {
        
    }

    @Override
    public void windowIconified(WindowEvent e) {
        
    }

    @Override
    public void windowDeiconified(WindowEvent e) {
        
    }
}
