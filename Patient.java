public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        diagnosis = "Not assigned";
        outstandingBalance = 0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        if (diagnosis == null || diagnosis.isBlank()) {
            this.diagnosis = "Not assigned";
        } else {
            this.diagnosis = diagnosis;
        }
        if (Double.isFinite(outstandingBalance) && outstandingBalance >= 0) {
            this.outstandingBalance = outstandingBalance;
        } else {
            this.outstandingBalance = 0;
        }
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public void setDiagnosis(String diagnosis) {
        if (diagnosis != null && !diagnosis.isBlank()) {
            this.diagnosis = diagnosis;
        }
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!Double.isFinite(amount) || amount <= 0) {
            return false;
        }
        double next = outstandingBalance + amount;
        if (!Double.isFinite(next)) {
            return false;
        }
        outstandingBalance = next;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!Double.isFinite(amount) || amount <= 0 || amount > outstandingBalance) {
            return false;
        }
        outstandingBalance = outstandingBalance - amount;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.println("Patient #" + id + " " + getName() + ", age " + getAge()
                + ", diagnosis: " + diagnosis + ", balance: " + outstandingBalance);
    }

    @Override
    public String toString() {
        return "Patient #" + id + " (" + getName() + ", " + diagnosis + ", balance=" + outstandingBalance + ")";
    }
}
