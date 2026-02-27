package nimblix.in.HealthCareHub.service;

import nimblix.in.HealthCareHub.model.Appointment;
import java.util.List;

public interface PatientService {

    // Get all appointments for a patient
    List<Appointment> getAppointmentHistory(Long patientId);

    // Get appointments by status
    List<Appointment> getAppointmentsByStatus(Long patientId, String status);
}