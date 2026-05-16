/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hospitalsystem;
import java.util.ArrayList;
/**
 *
 * @author bedo
 */
public class Hospitalsys {
    private ArrayList<Patient> patients;
    private ArrayList<Doctor> doctors;
    private ArrayList<Nurse> nurses;
    private ArrayList<Department> departments;
    private ArrayList<Appointment> appointments;
    private ArrayList<room> rooms;

    Hospitalsys() {

        patients = new ArrayList<>();
        doctors = new ArrayList<>();
        nurses = new ArrayList<>();
        departments = new ArrayList<>();
        appointments = new ArrayList<>();
        rooms = new ArrayList<>();
    }

    // =========================
    // PATIENT
    // =========================

    public void addPatient(Patient p) {
        if (p != null) patients.add(p);
    }

    public void removePatient(int id) {
        patients.removeIf(p -> p.getId() == id);
    }

    public Patient searchPatient(int id) {
        for (Patient p : patients)
            if (p.getId() == id) return p;
        return null;
    }

    public void displayPatients() {
        for (Patient p : patients) {
            p.displayinfo();
            System.out.println("----------------");
        }
    }

    // =========================
    // DOCTOR
    // =========================

    public void addDoctor(Doctor d) {
        if (d != null) doctors.add(d);
    }

    public void removeDoctor(int id) {
        doctors.removeIf(d -> d.getId() == id);
    }

    public Doctor searchDoctor(int id) {
        for (Doctor d : doctors)
            if (d.getId() == id) return d;
        return null;
    }

    public void displayDoctors() {
        for (Doctor d : doctors) {
            d.displayinfo();
            System.out.println("----------------");
        }
    }

    // =========================
    // NURSE
    // =========================

    public void addNurse(Nurse n) {
        if (n != null) nurses.add(n);
    }

    public void removeNurse(int id) {
        nurses.removeIf(n -> n.getId() == id);
    }

    public Nurse searchNurse(int id) {
        for (Nurse n : nurses)
            if (n.getId() == id) return n;
        return null;
    }

    public void displayNurses() {
        for (Nurse n : nurses) {
            n.displayinfo();
            System.out.println("----------------");
        }
    }

    // =========================
    // DEPARTMENT
    // =========================

    public void addDepartment(Department d) {
        if (d != null) departments.add(d);
    }

    public void removeDepartment(String name) {
        departments.removeIf(d ->
            d.getDepartmentName().equalsIgnoreCase(name));
    }

    public Department searchDepartment(String name) {
        for (Department d : departments)
            if (d.getDepartmentName().equalsIgnoreCase(name))
                return d;
        return null;
    }

    public void displayDepartments() {
        for (Department d : departments) {
            System.out.println("Department: " + d.getDepartmentName());
            d.displayDoctors();
            System.out.println("----------------");
        }
    }

    // =========================
    // APPOINTMENT
    // =========================

    public void createAppointment(Appointment a) {
        if (a != null) appointments.add(a);
    }

    public void displayAppointments() {
        for (Appointment a : appointments) {
            a.displayAppointment();
            System.out.println("----------------");
        }
        
    }
 public Appointment searchAppointment(int id) {
        for (Appointment a : appointments)
            if (a.getAppointmentId()==id)
                return a;
        return null;
   
 }
    public ArrayList<Doctor> getDoctorsList() {
    return doctors;
}

public ArrayList<Nurse> getNursesList() {
    return nurses;
}



}

