// Plane Tracker 
// SDEV-200 Final Project (12/19/26)
// Author: Carson Hebner

// abstract class that holds the logic for each plane
public abstract class Plane {

    private String aircraftType;
    private String toFrom;
    private int altitude;
    private String commercialOrPrivate;
    private String timeOfRecording;
    private String callsign;
    private static int planeCount;

    // constructor for the blank abstract plane
    public Plane(String aircraftType, String toFrom, int altitude, String callsign, String timeOfRecording,
            String commercialOrPrivate) {

        setAircraftType(aircraftType);
        setToFrom(toFrom);
        setAltitude(altitude);
        setCommercialOrPrivate(commercialOrPrivate);
        setTimeOfRecording(timeOfRecording);
        setCallsign(callsign);
        planeCount++;
    }

    // toString() method to convert indivisual planes into a string
    @Override
    public String toString() {
        return aircraftType + " | " + toFrom + " | " + altitude + " ft" + " | " + callsign + " | " + timeOfRecording + " | "
                + commercialOrPrivate;
    }

    // method for lowering plane count if you remove a plane from the list
    public static void decrementPlaneCount() {
        planeCount--;
    }

    // method for throwing exceptions
    private static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be blank.");
        }
        return value.trim();
    }

    // getter methods for each data type
    public String getAircraftType() {
        return aircraftType;
    }

    public String getToFrom() {
        return toFrom;
    }

    public int getAltitude() {
        return altitude;
    }

    public String getCommercialOrPrivate() {
        return commercialOrPrivate;
    }

    public String getTimeOfRecording() {
        return timeOfRecording;
    }

    public String getCallsign() {
        return callsign;
    }

    public static int getPlaneCount() {
        return planeCount;
    }

    // setter methods
    public final void setAircraftType(String aircraftType) {
        this.aircraftType = requireText(aircraftType, "Aircraft Type");
    }

    public final void setToFrom(String toFrom) {
        this.toFrom = requireText(toFrom, "To-From Location");
    }

    public final void setAltitude(int altitude) {
        this.altitude = altitude;
    }

    public final void setCommercialOrPrivate(String commercialOrPrivate) {
        this.commercialOrPrivate = requireText(commercialOrPrivate, "Commercial or Private");
    }

    public final void setTimeOfRecording(String timeOfRecording) {
        this.timeOfRecording = requireText(timeOfRecording, "Time of Recording");
    }

    public final void setCallsign(String callsign) {
        this.callsign = requireText(callsign, "Callsign");
    }

}
