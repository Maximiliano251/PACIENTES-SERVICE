package cl.nicolas.pacientes.service;

import cl.nicolas.pacientes.dto.PacienteResponseDTO;
import cl.nicolas.pacientes.dto.PacienteRequestDTO;
import cl.nicolas.pacientes.model.Paciente;
import cl.nicolas.pacientes.repository.PacienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PacienteService {

    private PacienteRepository pacienteRepository;

    public PacienteResponseDTO obtenerPorId(Long id){
        //Buscamos la entidad de la base de datos

        Paciente paciente = pacienteRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Paciente no encontrado"));

        //Mapear
        PacienteResponseDTO dto = new PacienteResponseDTO();
        dto.setId(paciente.getId());
        dto.setNombre(paciente.getNombre());
        dto.setDocumento(paciente.getDocumento());
        dto.setFechaNacimiento(paciente.getFechaNacimiento());

        return dto;
    }
            
    public PacienteResponseDTO guardar(PacienteRequestDTO pacienteRequestDTO){

        //Mapear
        Paciente paciente = new Paciente();
        paciente.setNombre(paciente.getNombre());
        paciente.setDocumento(paciente.getDocumento());
        paciente.setFechaNacimiento(paciente.getFechaNacimiento());

        //Guardamos la entidad
        Paciente pacienteGuardado = pacienteRepository.save(paciente);

        //Retornamos DTO de respuesta
        return mapToResponseDTO(pacienteGuardado);
    }

    private PacienteResponseDTO mapToResponseDTO(Paciente paciente){
        PacienteResponseDTO dto = new PacienteResponseDTO();
        dto.setId(paciente.getId());
        dto.setNombre(paciente.getNombre());
        dto.setDocumento(paciente.getDocumento());
        dto.setFechaNacimiento(paciente.getFechaNacimiento());

        return dto;
    }

}
