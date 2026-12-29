public class Department {
    private String name;
    private Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        if (name == null || name.isBlank()) {
            this.name = "General";
        } else {
            this.name = name;
        }
        this.doctors = doctors;
    }

    public void displayInfo() {
        System.out.println("Department: " + name);
        if (doctors == null) {
            return;
        }
        for (int i = 0; i < doctors.length; i++) {
            if (doctors[i] != null) {
                System.out.println("  " + doctors[i].rosterSummary());
            }
        }
    }
}
