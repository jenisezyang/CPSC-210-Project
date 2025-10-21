package persistence;

import java.io.*;
import org.json.JSONObject;
import model.Portfolio;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

public class JsonWriter {
    private static final int TAB = 4;
    private PrintWriter writer;
    private String destination;

    //EFFECTS: constructs the writer to write to destination file
    public JsonWriter(String destination) {
        this.destination = destination;
    }

    //MODIFIES: this
    // EFFECTS: opens writer; throws FileNotFoundException if destination file cannot
    // be opened for writing
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(new File(destination));

    }

    //MODIFIES: this
    //EFFECTS: writes JSON representation of portfolio to file
    public void write(Portfolio p) {
        JSONObject json = p.toJson();
        saveToFile(json.toString(TAB));
    }

    //MODIFIES: this
    //EFFECTS: closes writer 
    public void close() {
        writer.close();
    }

    //MODIFIES: this
    //EFFECTS: writes a string into file 
    public void saveToFile(String json) {
        writer.print(json);
    }



}
