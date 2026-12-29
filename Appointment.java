public class Appointment {
    private Patient patient;
    private Doctor doctor;
    private final AppointmentDetails details;

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }

    public void displayInfo() {
        System.out.println("Appointment (" + details + ") | Patient: " + patient.getName()
                + " | Doctor: " + doctor.getName() + " [" + doctor.getSpecialization() + "]");
    }
}
