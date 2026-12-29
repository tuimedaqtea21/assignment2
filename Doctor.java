public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        specialization = "Not assigned";
        salary = 0;
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        if (specialization == null || specialization.isBlank()) {
            this.specialization = "Not assigned";
        } else {
            this.specialization = specialization;
        }
        if (Double.isFinite(salary) && salary >= 0) {
            this.salary = salary;
        } else {
            this.salary = 0;
        }
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        if (specialization != null && !specialization.isBlank()) {
            this.specialization = specialization;
        }
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (Double.isFinite(salary) && salary >= 0) {
            this.salary = salary;
        }
    }

    String rosterSummary() {
        return "Dr. " + getName() + " (ID " + id + ") - " + specialization;
    }

    @Override
    public void displayInfo() {
        System.out.println("Doctor #" + id + " " + getName() + ", age " + getAge()
                + ", spec: " + specialization + ", salary: " + salary);
    }

    @Override
    public String toString() {
        return "Doctor #" + id + " (" + getName() + ", " + specialization + ", salary=" + salary + ")";
    }
}
