package ui;

import model.Event;
import model.EventLog;

// the printer that prints events logged
public class LogPrinter {

    private EventLog eventLog;

    // EFFECTS: create a new log printer with the event log
    public LogPrinter() {
        this.eventLog = EventLog.getInstance();
    }

    // EFFECTS: print all events logged to console
    public void printLog() {
        for (Event event : eventLog) {
            System.out.println(event.toString());
        }
    }
}
