package persistence;

import java.io.FileNotFoundException;

import org.json.JSONObject;

import model.CalorieCalculator;

// represent a writer that writes JSON representations of components of the calorie calculator into file
public class JsonWriter {

    // construct a writer that writes to destination file
    public JsonWriter(String destination) {

    }

    // MODIFIES: this
    // EFFECTS: open the writer
    // throw FileNotFoundException if the file where writer will write to is not found
    public void open() throws FileNotFoundException {

    }

    // MODIFIES: this
    // EFFECTS: close the writer
    public void close() {

    }

    // MODIFIES: this
    // EFFECTS: write string to file
    private void saveToFile(String json) {

    }

    // MODIFIES: this
    // EFFECTS: write JSON representation of calorie calculator to file
    public void write(CalorieCalculator cc) {

    }

    
}
