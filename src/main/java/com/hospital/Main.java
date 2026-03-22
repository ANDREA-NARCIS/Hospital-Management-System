package com.hospital;

import com.hospital.service.HospitalService;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HospitalService service = new HospitalService();

        while (true) {

            System.out.println("\n===== Hospital Management System =====");
            System.out.println("1. Add Doctor");
            System.out.println("2. Add Patient");
            System.out.println("3. Book Appointment");
            System.out.println("4. View Doctor Appointments");
            System.out.println("5. Patients by Date");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    sc.nextLine();
                    System.out.print("Enter Doctor Name: ");
                    String dname = sc.nextLine();

                    System.out.print("Enter Specialization: ");
                    String spec = sc.nextLine();

                    service.addDoctor(dname, spec);
                    System.out.println("Doctor added successfully!");
                    break;

                case 2:
                    sc.nextLine();
                    System.out.print("Enter Patient Name: ");
                    String pname = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    service.addPatient(pname, age);
                    System.out.println("Patient added successfully!");
                    break;

                case 3:
                    System.out.print("Enter Doctor ID: ");
                    int did = sc.nextInt();

                    System.out.print("Enter Patient ID: ");
                    int pid = sc.nextInt();

                    sc.nextLine();
                    System.out.print("Enter Date (YYYY-MM-DD): ");
                    String date = sc.nextLine();

                    service.bookAppointment(did, pid, LocalDate.parse(date));
                    System.out.println("Appointment booked!");
                    break;

                case 4:
                    System.out.print("Enter Doctor ID: ");
                    int docId = sc.nextInt();

                    service.getAppointmentsByDoctor(docId);
                    break;

                case 5:
                    sc.nextLine();
                    System.out.print("Enter Date (YYYY-MM-DD): ");
                    String d = sc.nextLine();

                    service.getPatientsByDate(LocalDate.parse(d));
                    break;

                case 6:
                    System.out.println("Exiting...");
                    System.exit(0);
            }
        }
    }
}