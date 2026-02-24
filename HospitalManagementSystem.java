import java.util.ArrayList;
import java.util.Scanner;

public class HospitalManagementSystem {

    static ArrayList<Patient> patients = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n🏥 HOSPITAL MANAGEMENT SYSTEM");
            System.out.println("1. Add Patient");
            System.out.println("2. View Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Discharge Patient");
            System.out.println("5. Total Patients");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> addPatient();
                case 2 -> viewPatients();
                case 3 -> searchPatient();
                case 4 -> dischargePatient();
                case 5 -> totalPatients();
                case 6 -> System.out.println("Exiting...");
                default -> System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    static void addPatient() {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Disease: ");
        String disease = sc.nextLine();

        patients.add(new Patient(id, name, age, disease));
        System.out.println("✅ Patient Added Successfully!");
    }

    static void viewPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patients found.");
            return;
        }

        for (Patient p : patients) {
            System.out.println(p);
        }
    }

    static void searchPatient() {
        System.out.print("Enter ID to search: ");
        int id = sc.nextInt();

        for (Patient p : patients) {
            if (p.getId() == id) {
                System.out.println("📌 Patient Found:");
                System.out.println(p);
                return;
            }
        }
        System.out.println("Patient not found.");
    }

    static void dischargePatient() {
        System.out.print("Enter ID to discharge: ");
        int id = sc.nextInt();

        patients.removeIf(p -> p.getId() == id);
        System.out.println("🗑 Patient Discharged (if existed).");
    }

    static void totalPatients() {
        System.out.println("👥 Total Patients: " + patients.size());
    }
}
