package org.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor @AllArgsConstructor
public class AgendaDto {
    private Integer idAgenda;
    private String fecha;
    private String hora;
    private String estado;

    // IDs para relacionar
    private Integer servicioId;
    private Integer profesorId;
    private Integer alumnoId;

    // Info extra útil para el frontend (evita hacer más llamadas)
    private String tituloServicio;
    private String nombreAlumno;
}
