package com.hospital.service;

import com.hospital.entity.*;
import com.hospital.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.time.LocalDate;
import java.util.List;

public class HospitalService {

    // ✅ Add Doctor
    public void addDoctor(String name, String specialization) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();
        Doctor doctor = new Doctor();
        doctor.setName(name);
        doctor.setSpecialization(specialization);
        em.persist(doctor);
        tx.commit();
        em.close();
    }

    // ✅ Add Patient
    public void addPatient(String name, int age) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();
        Patient patient = new Patient();
        patient.setName(name);
        patient.setAge(age);
        em.persist(patient);
        tx.commit();
        em.close();
    }

    // ✅ Book Appointment
    public void bookAppointment(int doctorId, int patientId, LocalDate date) {
        EntityManager em = JPAUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();

        Doctor doctor = em.find(Doctor.class, doctorId);
        Patient patient = em.find(Patient.class, patientId);

        Appointment ap = new Appointment();
        ap.setDoctor(doctor);
        ap.setPatient(patient);
        ap.setDate(date);

        em.persist(ap);

        tx.commit();
        em.close();
    }

    // ✅ Fetch all appointments for a doctor
    public void getAppointmentsByDoctor(int doctorId) {
        EntityManager em = JPAUtil.getEntityManager();

        List<Appointment> list = em.createQuery(
                "SELECT a FROM Appointment a WHERE a.doctor.id = :id",
                Appointment.class)
                .setParameter("id", doctorId)
                .getResultList();

        for (Appointment a : list) {
            System.out.println(
                    a.getPatient().getName() + " - " + a.getDate()
            );
        }

        em.close();
    }

    // ✅ List patients visited on a particular date
    public void getPatientsByDate(LocalDate date) {
        EntityManager em = JPAUtil.getEntityManager();

        List<Appointment> list = em.createQuery(
                "SELECT a FROM Appointment a WHERE a.date = :d",
                Appointment.class)
                .setParameter("d", date)
                .getResultList();

        for (Appointment a : list) {
            System.out.println(a.getPatient().getName());
        }

        em.close();
    }
}