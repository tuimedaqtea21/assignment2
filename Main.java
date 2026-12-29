import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Patient p1 = new Patient("Amina", 34, "Flu", 5000);
        Patient p2 = new Patient("Timur", 22, "Injury", 1500);
        Patient p3 = new Patient();
        p3.setName("Dana");
        p3.setAge(40);
        p3.setDiagnosis("Asthma");

        Doctor d1 = new Doctor("Rustam", 48, "Cardiology", 9000);
        Doctor d2 = new Doctor("Elena", 37, "Surgery", 8500);
        Doctor d3 = new Doctor();
        d3.setName("Arman");
        d3.setAge(52);
        d3.setSpecialization("Therapy");
        d3.setSalary(7000);

        Patient[] patients = {p1, p2, p3};
        Doctor[] doctors = {d1, d2, d3};

        Department[] departments = {
                new Department("Cardiology", new Doctor[]{d1, d3}),
                new Department("Surgery", new Doctor[]{d2})
        };

        Appointment[] appointments = {
                new Appointment(p1, d1, "2026-12-30", "10:00", "101"),
                new Appointment(p2, d2, "2026-12-30", "12:00", "202"),
                new Appointment(p3, d3, "2026-12-31", "15:00", "303")
        };

        Person[] people = {p1, p2, p3, d1, d2, d3};
        for (int i = 0; i < people.length; i++) {
            people[i].displayInfo();
        }

        d1.setSpecialization("Interventional Cardiology");
        System.out.println("Updated appointment: ");
        appointments[0].displayInfo();

        Scanner sc = new Scanner(System.in);
        int choice = -1;

        while (choice != 0) {
            System.out.println("\n1-Patients 2-Doctors 3-Departments 4-Appointments 5-Find 6-Charge 7-Pay 8-Spec 0-Exit");
            if (!sc.hasNextInt()) {
                System.out.println("Invalid input.");
                sc.nextLine();
                continue;
            }
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                for (int i = 0; i < patients.length; i++) patients[i].displayInfo();
            } else if (choice == 2) {
                for (int i = 0; i < doctors.length; i++) doctors[i].displayInfo();
            } else if (choice == 3) {
                for (int i = 0; i < departments.length; i++) departments[i].displayInfo();
            } else if (choice == 4) {
                for (int i = 0; i < appointments.length; i++) appointments[i].displayInfo();
            } else if (choice == 5) {
                System.out.print("ID: ");
                int id = sc.hasNextInt() ? sc.nextInt() : -1;
                sc.nextLine();
                boolean found = false;
                for (int i = 0; i < patients.length; i++) {
                    if (patients[i].getId() == id) { patients[i].displayInfo(); found = true; }
                }
                for (int i = 0; i < doctors.length; i++) {
                    if (doctors[i].getId() == id) { doctors[i].displayInfo(); found = true; }
                }
                if (!found) System.out.println("Not found.");
            } else if (choice == 6) {
                System.out.print("Patient ID: ");
                int id = sc.hasNextInt() ? sc.nextInt() : -1;
                System.out.print("Amount: ");
                double amt = sc.hasNextDouble() ? sc.nextDouble() : -1;
                sc.nextLine();
                Patient target = null;
                for (int i = 0; i < patients.length; i++) {
                    if (patients[i].getId() == id) target = patients[i];
                }
                if (target != null && target.addCharge(amt)) {
                    System.out.println("Balance: " + target.getOutstandingBalance());
                } else {
                    System.out.println("Rejected.");
                }
            } else if (choice == 7) {
                System.out.print("Patient ID: ");
                int id = sc.hasNextInt() ? sc.nextInt() : -1;
                System.out.print("Amount: ");
                double amt = sc.hasNextDouble() ? sc.nextDouble() : -1;
                sc.nextLine();
                Patient target = null;
                for (int i = 0; i < patients.length; i++) {
                    if (patients[i].getId() == id) target = patients[i];
                }
                if (target != null && target.payBill(amt)) {
                    System.out.println("Balance: " + target.getOutstandingBalance());
                } else {
                    System.out.println("Rejected.");
                }
            } else if (choice == 8) {
                System.out.print("Doctor ID: ");
                int id = sc.hasNextInt() ? sc.nextInt() : -1;
                sc.nextLine();
                Doctor target = null;
                for (int i = 0; i < doctors.length; i++) {
                    if (doctors[i].getId() == id) target = doctors[i];
                }
                if (target == null) {
                    System.out.println("Not found.");
                } else {
                    System.out.print("New specialization: ");
                    target.setSpecialization(sc.nextLine());
                    System.out.println("Updated: " + target.getSpecialization());
                }
            } else if (choice == 0) {
                System.out.println("Exit.");
            } else {
                System.out.println("Unknown option.");
            }
        }
        sc.close();
    }
}
