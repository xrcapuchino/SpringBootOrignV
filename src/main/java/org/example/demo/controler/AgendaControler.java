package org.example.demo.controler;

import lombok.AllArgsConstructor;
import org.example.demo.dto.AgendaDto;
import org.example.demo.model.Agenda;
import org.example.demo.model.Servicio;
import org.example.demo.model.Usuario;
import org.example.demo.service.AgendaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.stream.Collectors;

@RequestMapping("/Saber_Share/api")
@RestController
@AllArgsConstructor
public class AgendaControler {

    private final AgendaService service;

    // --- NUEVO MÉTODO: TRAER TODO PARA POSTMAN ---
    @GetMapping("/agenda")
    public ResponseEntity<List<AgendaDto>> listarTodo() {
        List<Agenda> list = service.getAll();

        if (list == null || list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        List<AgendaDto> dtos = list.stream()
                .map(this::toDto)
                .collect(Collectors.toList());

        return ResponseEntity.ok(dtos);
    }
    // ---------------------------------------------

    @GetMapping("/agenda/servicio/{idServicio}")
    public ResponseEntity<List<AgendaDto>> getByServicio(@PathVariable Integer idServicio) {
        List<Agenda> list = service.getAll();
        if (list == null) return ResponseEntity.notFound().build();
        List<AgendaDto> filtrados = list.stream()
                .filter(a -> a.getServicio() != null && a.getServicio().getIdServicios().equals(idServicio))
                .map(this::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(filtrados);
    }

    @GetMapping("/agenda/usuario/{idUsuario}")
    public ResponseEntity<List<AgendaDto>> getByUsuario(@PathVariable Integer idUsuario) {
        List<Agenda> list = service.getAll();
        if (list == null) return ResponseEntity.notFound().build();
        List<AgendaDto> misClases = list.stream()
                .filter(a -> (a.getAlumno() != null && a.getAlumno().getIdUsuario().equals(idUsuario)) ||
                        (a.getProfesor() != null && a.getProfesor().getIdUsuario().equals(idUsuario)))
                .map(this::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(misClases);
    }

    @PostMapping("/agenda")
    public ResponseEntity<AgendaDto> crearDisponibilidad(@RequestBody AgendaDto dto) {
        Agenda a = Agenda.builder()
                .fecha(LocalDate.parse(dto.getFecha()))
                .hora(LocalTime.parse(dto.getHora()))
                .estado("DISPONIBLE") // Nace disponible
                .servicio(Servicio.builder().idServicios(dto.getServicioId()).build())
                .profesor(Usuario.builder().idUsuario(dto.getProfesorId()).build())
                .build();
        service.save(a);
        return ResponseEntity.ok(toDto(a));
    }

    @PutMapping("/agenda/reservar/{idAgenda}")
    public ResponseEntity<AgendaDto> reservar(@PathVariable Integer idAgenda, @RequestParam Integer idAlumno) {
        Agenda agenda = service.getById(idAgenda);
        if (agenda == null) return ResponseEntity.notFound().build();
        if (!"DISPONIBLE".equals(agenda.getEstado())) {
            return ResponseEntity.badRequest().build(); // Ya está ocupado
        }
        agenda.setEstado("RESERVADA");
        agenda.setAlumno(Usuario.builder().idUsuario(idAlumno).build());
        service.update(idAgenda, agenda);
        return ResponseEntity.ok(toDto(agenda));
    }

    private AgendaDto toDto(Agenda a) {
        return AgendaDto.builder()
                .idAgenda(a.getIdAgenda())
                .fecha(a.getFecha().toString())
                .hora(a.getHora().toString())
                .estado(a.getEstado())
                .servicioId(a.getServicio() != null ? a.getServicio().getIdServicios() : null)
                .profesorId(a.getProfesor() != null ? a.getProfesor().getIdUsuario() : null)
                .alumnoId(a.getAlumno() != null ? a.getAlumno().getIdUsuario() : null)
                .tituloServicio(a.getServicio() != null ? a.getServicio().getTitSer() : "")
                .nombreAlumno(a.getAlumno() != null ? a.getAlumno().getNomUsu() + " " + a.getAlumno().getApeUsu() : "N/A")
                .build();
    }

    @DeleteMapping("/agenda/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}