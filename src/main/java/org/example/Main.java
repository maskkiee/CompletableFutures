package org.example;

import reception.model.*;

import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

    private static final PatientRegistry patients = new PatientRegistry();
    private static final DoctorSchedule doctors = new DoctorSchedule();

    public static void main(String[] args) {
        ExecutorService pool = Executors.newFixedThreadPool(8);
        try {
            showSequential();
            showParallel(pool);
            showError();
        } finally {
            pool.shutdown();
        }
    }

    private static String sequential(String patientID, String doctorID) {
        Patient patient = patients.query(patientID);
        Doctor doctor;
        try {
            doctor = doctors.query(doctorID);
        } catch (RuntimeException e) {
            System.out.println("Error: doctor unavailable");
            doctor = Doctor.notRespond(doctorID);
        }
        return new Summary(patient, doctor).toLine();
    }

    private static CompletableFuture<String> parallel(String patientID, String doctorID, ExecutorService pool) {
        CompletableFuture<Patient> patient = CompletableFuture.supplyAsync(() -> patients.query(patientID), pool);
        CompletableFuture<Doctor> doctor = CompletableFuture.supplyAsync(() -> doctors.query(doctorID), pool)
                .exceptionally(e -> Doctor.notRespond(doctorID));
        return patient.thenCombine(doctor, Summary::new).thenApply(Summary::toLine);
    }

    private static Optional<Doctor> noDoctor(String doctorID) {
        Doctor.notRespond(doctorID);
        return Optional.empty();
    }

    private static void showSequential() {
        long start = System.currentTimeMillis();
        String sequence = sequential("1", "1");
        long end = System.currentTimeMillis();
        long time = end - start;
        System.out.println("Sequential Time: " + time);
    }

    private static void showParallel(ExecutorService pool) {
        long start = System.currentTimeMillis();
        String parallel = parallel("1", "1", pool).join();
        long end = System.currentTimeMillis();
        long time = end - start;
        System.out.println("Parallel Time: " + time);
    }

    private static void showError() {
        for (int i = 0; i <= 2; i++) {
            String sequence = sequential("1", "1");
        }
    }
}