public class AppointmentDetails {
    private String date;
    private String time;
    private String room;

    public AppointmentDetails(String date, String time, String room) {
        this.date = (date == null || date.isBlank()) ? "TBD" : date;
        this.time = (time == null || time.isBlank()) ? "TBD" : time;
        this.room = (room == null || room.isBlank()) ? "Not assigned" : room;
    }

    @Override
    public String toString() {
        return date + " " + time + ", room " + room;
    }
}
