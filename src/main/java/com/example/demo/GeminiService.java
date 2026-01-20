package com.example.demo;

import com.google.cloud.vertexai.api.GenerateContentResponse;
import com.google.cloud.vertexai.generativeai.GenerativeModel;

import java.io.IOException;

public class GeminiService {

    private final GenerativeModel generativeModel;

    public GeminiService() {
        // Gemini service initialization is currently halted.
        this.generativeModel = null;
    }

    public String generatePatientSummary(Patient patient, PatientClinicalSummary summary) throws IOException {
        if (generativeModel == null) {
            return "Gemini service is currently disabled.\n\n" +
                    "This is a placeholder for the patient summary for " + patient.getName() + ".\n\n" +
                    "A real summary would be generated here by Gemini.";
        }

        String prompt = "Generate a concise clinical summary for the following patient based on the provided data. The summary should be suitable for a healthcare provider to quickly understand the patient's status.\n\n" +
                "Patient Information:\n" +
                "- Name: " + patient.getName() + "\n" +
                "- National ID (NIN): " + patient.getNin() + "\n" +
                "- Date of Birth: " + patient.getDob() + "\n" +
                "- Gender: " + patient.getGender() + "\n" +
                "- Blood Group: " + patient.getBloodGroup() + "\n\n" +
                "Clinical Information:\n" +
                "- Allergies: " + summary.getAllergies() + "\n" +
                "- Chronic Conditions: " + summary.getChronicConditions() + "\n" +
                "- Last Recorded Diagnosis: " + summary.getLastDiagnosis() + " on " + summary.getLastVisitDate() + "\n" +
                "- Last Visit Details: " + summary.getLastVisitDescription() + "\n\n" +
                "Generated Summary:";


        GenerateContentResponse response = generativeModel.generateContent(prompt);
        return response.toString();

    }
}
