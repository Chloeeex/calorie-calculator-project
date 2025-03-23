package ui.tabs;

import javax.swing.*;

import model.CalorieCalculator;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileNotFoundException;
import java.io.IOException;

import ui.CalorieCalculatorGUI;

// Based on HomeTab class of SmartHome: https://github.students.cs.ubc.ca/CPSC210/LongFormProblemStarters
// the home tab that allows user to register, save, and load the calorie calculator
public class HomeTab extends Tab {

    private static final String JSON_STORE = "./data/calorieCalculator.json";
    private static final String GREETING = "Welcome to Calorie Calculator!";
    private static final String INIT_SUCCESSFUL = "";
    private JLabel greeting;
    private JLabel successful;
    private JsonReader reader = new JsonReader(JSON_STORE);
    private JsonWriter writer = new JsonWriter(JSON_STORE);

    // REQUIRES: CalorieCalculatorGUI controller that holds this tab
    // EFFECTS: create a home tab for console with a controller, register button, load button,
    // save button, a greeting, and a label to show if loading/saving has been done successfully
    public HomeTab(CalorieCalculatorGUI controller) {
        super(controller);

        setLayout(new GridLayout(4, 1));

        placeGreeting();
        placeRegisterButton();
        placeSucccessful();
        placeLoadButton();
        placeSaveButton();

    }

    // MODIFIES: this
    // EFFECTS: create greeting at the top of console
    private void placeGreeting() {
        greeting = new JLabel(GREETING, JLabel.CENTER);
        greeting.setSize(WIDTH, HEIGHT / 3);
        greeting.setFont(new Font(null, Font.BOLD, 20));
        this.add(greeting);
    }

    // MODIFIES: this
    // EFFECTS: create text informing whether the save/load was successful
    // under the registration button
    private void placeSucccessful() {
        successful = new JLabel(INIT_SUCCESSFUL, JLabel.CENTER);
        successful.setSize(WIDTH, HEIGHT / 3);
        this.add(successful);
    }

    // MODIFIES: this
    // EFFECTS: create Save button that saves the Calorie Calculator when clicked
    private void placeSaveButton() {
        JButton save = new JButton("save");

        save.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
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
        });

        this.add(save);
    }

    // MODIFIES: this
    // EFFECTS: create Load button that loads the Calorie Calculator when clicked
    private void placeLoadButton() {
        JButton load = new JButton("load");

        load.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                CalorieCalculator cc = getController().getCalorieCalculator();
                try {
                    cc = reader.read();
                    getController().displayCalculator(cc);
                    successful.setText("Calorie Calculator loaded successfully!");
                } catch (IOException exception) {
                    successful.setText("Can not load Calorie Calculator");
                }

            }
        });

        this.add(load);
    }

    // MODIFIES: this
    // EFFECTS: create Register button that will make a pop up window for inputing
    // information when clicked
    private void placeRegisterButton() {

    }
}
