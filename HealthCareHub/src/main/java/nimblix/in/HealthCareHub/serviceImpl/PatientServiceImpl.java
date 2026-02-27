package nimblix.in.HealthCareHub.serviceImpl;

import nimblix.in.HealthCareHub.exception.UserNotFoundException;
import nimblix.in.HealthCareHub.model.Appointment;
import nimblix.in.HealthCareHub.repository.AppointmentRepository;
import nimblix.in.HealthCareHub.repository.PatientRepository;
import nimblix.in.HealthCareHub.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PatientServiceImpl implements PatientService {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Autowired
    private PatientRepository patientRepository;

    // ✅ Get all appointment history of patient
    @Override
    public List<Appointment> getAppointmentHistory(Long patientId) {

        // Check if patient exists
        patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new UserNotFoundException("Patient not found with id: " + patientId));

        // Return all appointments
        return appointmentRepository.findByPatientId(patientId);
    }

    // ✅ Get appointments by status
    @Override
    public List<Appointment> getAppointmentsByStatus(Long patientId, String status) {

        // Check if patient exists
        patientRepository.findById(patientId)
                .orElseThrow(() ->
                        new UserNotFoundException("Patient not found with id: " + patientId));

        // Return filtered appointments
        return appointmentRepository.findByPatientIdAndStatus(patientId, status);
    }
}