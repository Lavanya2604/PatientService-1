package com.example.demo.util;

public class Constants {

    private Constants() {
        // Prevent instantiation
    }

    // Success Messages
    public static final String PATIENT_CREATED = "Patient created successfully.";

    public static final String PATIENT_UPDATED = "Patient updated successfully.";

    public static final String PATIENT_DELETED = "Patient deleted successfully.";

    public static final String PATIENT_FETCHED = "Patient details fetched successfully.";

    // Error Messages
    public static final String PATIENT_NOT_FOUND = "Patient not found with ID: ";

    public static final String INVALID_PATIENT_ID = "Invalid Patient ID.";

    public static final String INTERNAL_SERVER_ERROR = "Something went wrong. Please try again later.";
}
