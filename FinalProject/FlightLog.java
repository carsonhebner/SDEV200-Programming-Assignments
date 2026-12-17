// Plane Tracker 
// SDEV-200 Final Project (12/19/26)
// Author: Carson Hebner

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.LinkedList;
import java.util.Scanner;

// Holds all the “completed/filled” plane objects from LoggedPlane (list of all the planes I have recorded)
public class FlightLog {

    private LinkedList<LoggedPlane> planeList;
    private String filePath;
    private String lastSaved = "Never";

    // constructor for making the list
    public FlightLog(String filePath) {
        planeList = new LinkedList<LoggedPlane>();
        this.filePath = filePath;
    }

    // method for adding each plane to planeList
    public void addPlane(LoggedPlane newPlane) {
        planeList.add(newPlane);

    }

    // method for returning planes from the planeList
    public LinkedList<LoggedPlane> getPlanes() {
        return planeList;
    }

    // method for returning the last five planes I added
    public LinkedList<LoggedPlane> getLastFive() {
        LinkedList<LoggedPlane> lastFiveList = new LinkedList<LoggedPlane>();

        if (planeList.size() < 5) {
            return planeList;

        } else {
            for (int i = planeList.size() - 5; i < planeList.size(); i++) {
                lastFiveList.add(planeList.get(i));
            }
        }

        return lastFiveList;
    }

    // method for getting the time you last saved the program
    public String getLastSaved() {
        return lastSaved;
    }

    // method for removing a plane from the list
    public boolean removePlane(LoggedPlane plane) {
        boolean removed = planeList.remove(plane);
        if (removed) {
            Plane.decrementPlaneCount();
        }
        return removed;
    }

    // method for saving planes to a text file so when you close the program you dont lose your list upon reopening
    public boolean saveToFile() {
        boolean saved = false;
        try (PrintWriter out = new PrintWriter(filePath)) {
            for (LoggedPlane plane : planeList) {
                out.println(plane.getAircraftType() + "|" + plane.getToFrom() + "|" + plane.getAltitude() + "|" + plane.getCallsign() + "|" + plane.getTimeOfRecording() + "|" + plane.getCommercialOrPrivate());
            }
            saved = true;
            lastSaved = java.time.LocalTime.now().withNano(0).toString();
        } catch (FileNotFoundException e) {
        }
        return saved;
    }

    // method for loading planes from your save file
    public void loadFromFile() {
        try (Scanner in = new Scanner(new File(filePath))) {
            while (in.hasNextLine()) {
                String line = in.nextLine();
                String[] parts = line.split("\\|");
                if (parts.length != 6) {
                    continue;
                }
                try {
                    LoggedPlane loadEachPlane = new LoggedPlane(parts[0].trim(), parts[1].trim(), Integer.parseInt(parts[2].trim()), parts[3].trim(), parts[4].trim(), parts[5].trim());
                    addPlane(loadEachPlane);
                } catch (IllegalArgumentException e) {
                    // bad user input, skip it and keep loading
                }
            }
        } catch (FileNotFoundException e) {
            // first run, no file yet
        }
    }

}
