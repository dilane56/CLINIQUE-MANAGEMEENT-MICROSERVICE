package com.clinique.user.mapper;

import com.clinique.user.dto.patient.PatientDTO;
import com.clinique.user.dto.patient.PatientResponseDTO;
import com.clinique.user.model.Patient;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PatientMapper {
    private final ModelMapper modelMapper;

    public PatientMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    public Patient patientDtoToPatient(PatientDTO patientDTO) {
        return modelMapper.map(patientDTO, Patient.class);
    }

    public PatientDTO patientToPatientDto(Patient patient) {
        return modelMapper.map(patient, PatientDTO.class);
    }

    public PatientResponseDTO patientToPatientResponseDTO(Patient patient) {
        return modelMapper.map(patient, PatientResponseDTO.class);
    }

    public List<PatientResponseDTO> patientListToPatientResponseDtoList(List<Patient> patientList) {
        return patientList.stream()
                .map(this::patientToPatientResponseDTO)
                .toList();
    }
}
