package ui.Tabs;

import javax.swing.*;

import model.CalorieCalculator;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;

import ui.CalorieCalculatorGUI;

// represent the home tab
public class HomeTab extends Tab {

    private static final String JSON_STORE = "./data/calorieCalculator.json";
    private static final String GREETING = "Welcome to Calorie Calculator!";
    private static final String INIT_SUCCESSFUL = "Welcome to Calorie Calculator!";
    private JLabel greeting;
    private JLabel successful;
    private JsonReader reader = new JsonReader(JSON_STORE);
    private JsonWriter writer = new JsonWriter(JSON_STORE);

    // REQUIRES: CalorieCalculatorGUI controller that holds this tab
    // EFFECTS: create a home tab for console with register button, load button, save button, 
    // and a greeting
    public HomeTab(CalorieCalculatorGUI controller) {
        super(controller);

        setLayout(new GridLayout(4, 1));

        placeGreeting();
        placeRegisterButton();
        placeSucccessful();
        placeLoadButton();
        placeSaveButton();

    }

    // EFFECTS: create greeting at the top of console
    private void placeGreeting() {
        greeting = new JLabel(GREETING, JLabel.CENTER);
        greeting.setSize(WIDTH, HEIGHT/3);
        this.add(greeting);
    }

    // EFFECTS: create text informing whether the save/load was successful
    // under the registration button
    private void placeSucccessful() {
        successful = new JLabel(INIT_SUCCESSFUL, JLabel.CENTER);
        successful.setSize(WIDTH, HEIGHT/3);
        this.add(successful);
    }

    // EFFECTS: create Save button that saves the Calorie Calculator when clicked
    private void placeSaveButton() {
        JButton save = new JButton("save");
        save.setActionCommand("save");

        save.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (e.getActionCommand().equals("save")) {
                    CalorieCalculator cc = getController().getCalorieCalculator();
                    try {
                        writer.open();
                        writer.write(cc);
                        writer.close();
                        successful.setText("Calorie Calculator saved successfully!");
                    } catch (FileNotFoundException exception) {
                        successful.setText("Can not save Calorie Calculator");
                    }
                }
            }
        });
    }

    // MODIFIES: this
    // EFFECTS: create Load button that loads the Calorie Calculator when clicked
    private void placeLoadButton() {

    }

    // EFFECTS: create Register button that will make a pop up window for inputing information
    // when clicked
    private void placeRegisterButton() {

    }
}
