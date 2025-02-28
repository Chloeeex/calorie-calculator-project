package persistence;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

import org.json.JSONObject;

import model.CalorieCalculator;

// // based on JsonWriter class in JSONSERIALIZATIONDEMO https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git
// represent a writer that writes JSON representations of components of the calorie calculator into file
public class JsonWriter {
    private static final int TAB = 4;
    private PrintWriter writer;
    private String destination;

    // construct a writer that writes to destination file
    public JsonWriter(String destination) {
        this.destination = destination;
    }

    // MODIFIES: this
    // EFFECTS: open the writer
    // throw FileNotFoundException if the file where writer will write to is not found
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(new File(destination));
    }

    // MODIFIES: this
    // EFFECTS: close the writer
    public void close() {
        writer.close();
    }

    // MODIFIES: this
    // EFFECTS: write string to file
    private void saveToFile(String json) {
        writer.print(json);
    }

    // MODIFIES: this
    // EFFECTS: write JSON representation of calorie calculator to file
    public void write(CalorieCalculator cc) {
        JSONObject json = cc.toJson();
        saveToFile(json.toString(TAB));
    }

    
}
