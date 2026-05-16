/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hospitalsystem;
import java.util.Scanner;
/**
 *
 * @author bedo
 */
public class HospitalSystem {

    
    public static void main(String[] args) {
      

    
        Hospitalsys hospital = new Hospitalsys();
        Scanner input = new Scanner(System.in);

        int choice;

          do {

            System.out.println("\n===== HOSPITAL SYSTEM =====");
            System.out.println("1. Patients");
            System.out.println("2. Doctors");
            System.out.println("3. Nurses");
            System.out.println("4. Departments");
            System.out.println("5. Appointments");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            choice = input.nextInt();

            switch (choice) {

                // =========================
                // PATIENTS
                // =========================
                case 1: {
                    int c;

                    do {
                        System.out.println("\n--- PATIENT MENU ---");
                        System.out.println("1. Add");
                        System.out.println("2. Remove");
                        System.out.println("3. Search");
                        System.out.println("4. Display");
                        System.out.println("5. Back");

                        c = input.nextInt();

                        switch (c) {

                            case 1:
                                try {
                                    System.out.print("ID: ");
                                    int id = input.nextInt();
                                    input.nextLine();

                                    System.out.print("Name: ");
                                    String name = input.nextLine();

                                    System.out.print("Age: ");
                                    int age = input.nextInt();
                                    input.nextLine();

                                    System.out.print("Gender: ");
                                    String gender = input.nextLine();

                                    System.out.print("Disease: ");
                                    String disease = input.nextLine();

                                    System.out.print("Blood Type: ");
                                    String blood = input.nextLine();

                                    System.out.print("Allergies: ");
                                    String allergies = input.nextLine();

                                    System.out.print("Diagnosis: ");
                                    String diagnosis = input.nextLine();

                                    MedicalRecord mr =
                                            new MedicalRecord(
                                                    blood,
                                                    allergies,
                                                    diagnosis);

                                    Patient p =
                                            new Patient(
                                                    id,
                                                    name,
                                                   gender,
                                                    age,
                                                    disease,
                                                    mr);

                                    hospital.addPatient(p);

                                    System.out.println("Added.");

                                } catch (Exception e) {
                                    System.out.println("Invalid.");
                                    input.nextLine();
                                }
                                break;

                            case 2:
                                System.out.print("ID: ");
                                hospital.removePatient(input.nextInt());
                                break;

                            case 3:
                                System.out.print("ID: ");
                                Patient p =
                                        hospital.searchPatient(
                                                input.nextInt());

                                if (p != null)
                                    p.displayinfo();
                                else
                                    System.out.println("Not found.");
                                break;

                            case 4:
                                hospital.displayPatients();
                                break;
                        }

                    } while (c != 5);

                    break;
                }

                // =========================
                // DOCTORS
                // =========================
                case 2: {

                    int c;

                    do {
                        System.out.println("\n--- DOCTOR MENU ---");
                        System.out.println("1. Add");
                        System.out.println("2. Remove");
                        System.out.println("3. Search");
                        System.out.println("4. Display");
                        System.out.println("5. Back");

                        c = input.nextInt();

                        switch (c) {

                            case 1:
                                try {
                                    System.out.print("ID: ");
                                    int id = input.nextInt();
                                    input.nextLine();

                                    System.out.print("Name: ");
                                    String name = input.nextLine();

                                    System.out.print("Age: ");
                                    int age = input.nextInt();
                                    input.nextLine();

                                    System.out.print("Gender: ");
                                    String gender = input.nextLine();

                                    System.out.print("Specialization: ");
                                    String spec = input.nextLine();

                                    System.out.print("Salary: ");
                                    double salary = input.nextDouble();
                                    input.nextLine();

                                    System.out.print("Level: ");
                                    String level = input.nextLine();

                                    Doctor d =
                                            new Doctor(
                                                    id,
                                                    name,
                                                  gender,
                                                    age,
                                                    spec,
                                                    salary,
                                                    level);

                                    hospital.addDoctor(d);

                                    System.out.println("Added.");

                                } catch (Exception e) {
                                    System.out.println("Invalid.");
                                    input.nextLine();
                                }
                                break;

                            case 2:
                                System.out.print("ID: ");
                                hospital.removeDoctor(input.nextInt());
                                break;

                            case 3:
                                System.out.print("ID: ");
                                Doctor d =
                                        hospital.searchDoctor(
                                                input.nextInt());

                                if (d != null)
                                    d.displayinfo();
                                else
                                    System.out.println("Not found.");
                                break;

                            case 4:
                                hospital.displayDoctors();
                                break;
                        }

                    } while (c != 5);

                    break;
                }

                // =========================
                // NURSES
                // =========================
                case 3: {

                    int c;

                    do {

                        System.out.println("\n--- NURSE MENU ---");
                        System.out.println("1. Add");
                        System.out.println("2. Remove");
                        System.out.println("3. Search");
                        System.out.println("4. Display");
                        System.out.println("5. Back");

                        c = input.nextInt();

                        switch (c) {

                            case 1:
                                try {
                                    System.out.print("ID: ");
                                    int id = input.nextInt();
                                    input.nextLine();

                                    System.out.print("Name: ");
                                    String name = input.nextLine();

                                    System.out.print("Age: ");
                                    int age = input.nextInt();
                                    input.nextLine();

                                    System.out.print("Gender: ");
                                    String gender = input.nextLine();

                                    System.out.print("Shift: ");
                                    String shift = input.nextLine();

                                    System.out.print("Experience: ");
                                    int exp = input.nextInt();

                                    Nurse n =
                                            new Nurse(
                                                    id,
                                                    name,
                                                  gender,
                                                    age,
                                                    shift,
                                                    exp);

                                    hospital.addNurse(n);

                                } catch (Exception e) {
                                    System.out.println("Invalid.");
                                    input.nextLine();
                                }
                                break;

                            case 2:
                                System.out.print("ID: ");
                                hospital.removeNurse(input.nextInt());
                                break;

                            case 3:
                                System.out.print("ID: ");
                                Nurse n =
                                        hospital.searchNurse(
                                                input.nextInt());

                                if (n != null)
                                    n.displayinfo();
                                else
                                    System.out.println("Not found.");
                                break;

                            case 4:
                                hospital.displayNurses();
                                break;
                        }

                    } while (c != 5);

                    break;
                }

                // =========================
                // DEPARTMENTS
                // =========================
                case 4: {

                    int c;

                    do {

                        System.out.println("\n--- DEPARTMENT MENU ---");
                        System.out.println("1. Add");
                        System.out.println("2. Remove");
                        System.out.println("3. Search");
                        System.out.println("4. Display");
                        System.out.println("5. Back");

                        c = input.nextInt();
                        input.nextLine();

                        switch (c) {

                            case 1:
                                System.out.print("Name: ");
                                hospital.addDepartment(
                                        new Department(
                                                input.nextLine()));
                                break;

                            case 2:
                                System.out.print("Name: ");
                                hospital.removeDepartment(
                                        input.nextLine());
                                break;

                            case 3:
                                System.out.print("Name: ");

                                Department dep =
                                        hospital.searchDepartment(
                                                input.nextLine());

                                if (dep != null)
                                    System.out.println(
                                            dep.getDepartmentName());
                                else
                                    System.out.println("Not found.");
                                break;

                            case 4:
                                hospital.displayDepartments();
                                break;
                        }

                    } while (c != 5);

                    break;
                }

                // =========================
                // APPOINTMENTS
                // =========================
           case 5: {

    int c;

    do {

        System.out.println("\n--- APPOINTMENT MENU ---");
        System.out.println("1. Create Appointment");
        System.out.println("2. Search Appointment");
        System.out.println("3. Display All Appointments");
        System.out.println("4. Back");

        c = input.nextInt();

        switch (c) {

            // CREATE
            case 1:

                try {

                    System.out.print("Appointment ID: ");
                    int id = input.nextInt();

                    System.out.print("Patient ID: ");
                    int pid = input.nextInt();

                    System.out.print("Doctor ID: ");
                    int did = input.nextInt();
                    input.nextLine();

                    Patient p = hospital.searchPatient(pid);
                    Doctor d = hospital.searchDoctor(did);

                    if (p == null || d == null) {

                        System.out.println("Invalid IDs");
                        break;
                    }

                    System.out.print("Date: ");
                    String date = input.nextLine();

                    System.out.print("Time: ");
                    String time = input.nextLine();

                    Appointment a =
                            new Appointment(
                                    id,
                                    p,
                                    d,
                                    date,
                                    time);

                    hospital.createAppointment(a);

                    System.out.println("Appointment created.");

                } catch (Exception e) {

                    System.out.println("Invalid input.");
                    input.nextLine();
                }

                break;

            // SEARCH
            case 2:

                System.out.print("Enter Appointment ID: ");
                int searchId = input.nextInt();

                Appointment found =
                        hospital.searchAppointment(searchId);

                if (found != null)
                    found.displayAppointment();
                else
                    System.out.println("Appointment not found.");

                break;

            // DISPLAY ALL
            case 3:

                hospital.displayAppointments();

                break;
        }

    } while (c != 4);

    break;
}

                case 6:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 6);

        input.close();
    }
}