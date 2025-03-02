package persistence;

import org.json.JSONObject;

// based on Writable interface in JSONSERIALIZATIONDEMO https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo.git
public interface Writable {

    // EFFECTS: return this as JSON object
    JSONObject toJson();
}
