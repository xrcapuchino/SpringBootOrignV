package org.example.demo.controler;

import lombok.AllArgsConstructor;
import org.example.demo.dto.HistorialDto;
import org.example.demo.model.Curso;
import org.example.demo.model.Historial;
import org.example.demo.model.Servicio;
import org.example.demo.model.Usuario;
import org.example.demo.service.HistorialService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RequestMapping("/Saber_Share/api")
@RestController
@AllArgsConstructor
public class HistorialControler {

    private final HistorialService historialService;

    // 1. LISTAR TODOS
    @GetMapping("/historial")
    public ResponseEntity<List<HistorialDto>> list() {
        List<Historial> entities = historialService.getAll();
        List<HistorialDto> dtos = entities.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    // 2. OBTENER POR ID
    @GetMapping("/historial/{id}")
    public ResponseEntity<HistorialDto> getById(@PathVariable Integer id) {
        Historial entidad = historialService.getById(id);
        if (entidad == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(toDto(entidad));
    }

    // 3. OBTENER POR CURSO (Esto lo usa VerAlumnos)
    @GetMapping("/historial/curso/{idCurso}")
    public ResponseEntity<List<HistorialDto>> getByCurso(@PathVariable Integer idCurso) {
        List<Historial> lista = historialService.getAll();
        if (lista == null) return ResponseEntity.notFound().build();

        List<HistorialDto> filtrados = lista.stream()
                .filter(h -> h.getCurso() != null && h.getCurso().getIdCurso().equals(idCurso))
                .map(this::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(filtrados);
    }

    // 4. OBTENER POR USUARIO
    @GetMapping("/historial/usuario/{usuarioId}")
    public ResponseEntity<List<HistorialDto>> getByUsuario(@PathVariable Integer usuarioId) {
        List<Historial> lista = historialService.getByUsuario(usuarioId);
        if (lista == null || lista.isEmpty()) {
            return ResponseEntity.ok(List.of());
        }
        List<HistorialDto> dtos = lista.stream()
                .map(this::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(dtos);
    }

    // 5. GUARDAR (COMPRAR)
    @PostMapping("/historial")
    public ResponseEntity<HistorialDto> save(@RequestBody HistorialDto dto) {
        // Resolver ID de usuario
        Integer idUser = dto.getUsuarioId();
        if (idUser == null) {
            idUser = dto.getUsuario_idUsuario();
        }

        if (idUser == null) {
            return ResponseEntity.badRequest().build();
        }

        Historial entidad = Historial.builder()
                .fechapago(dto.getFechapago() != null ? LocalDate.parse(dto.getFechapago()) : LocalDate.now())
                .pago(dto.getPago())
                .usuario(Usuario.builder().idUsuario(idUser).build())
                .curso(dto.getCursoId() != null ? Curso.builder().idCurso(dto.getCursoId()).build() : null)
                .servicio(dto.getServicioId() != null ? Servicio.builder().idServicios(dto.getServicioId()).build() : null)
                .build();

        Historial saved = historialService.save(entidad);

        return ResponseEntity
                .created(URI.create("/Saber_Share/api/historial/" + saved.getIdHistorial()))
                .body(toDto(saved));
    }

    // --- CONVERTIDOR ENTIDAD -> DTO (MODIFICADO) ---
    private HistorialDto toDto(Historial h) {
        // Obtenemos el nombre real del alumno
        String nombreAlumno = "Usuario Desconocido";
        if (h.getUsuario() != null) {
            nombreAlumno = h.getUsuario().getNomUsu() + " " + h.getUsuario().getApeUsu();
        }

        return HistorialDto.builder()
                .idHistorial(h.getIdHistorial())
                .fechapago(h.getFechapago() != null ? h.getFechapago().toString() : null)
                .pago(h.getPago())
                // IDs
                .usuarioId(h.getUsuario() != null ? h.getUsuario().getIdUsuario() : null)
                .usuario_idUsuario(h.getUsuario() != null ? h.getUsuario().getIdUsuario() : null)
                .cursoId(h.getCurso() != null ? h.getCurso().getIdCurso() : null)
                .servicioId(h.getServicio() != null ? h.getServicio().getIdServicios() : null)
                // Extras
                .tituloCurso(h.getCurso() != null ? h.getCurso().getTitCur() : null)
                .tituloServicio(h.getServicio() != null ? h.getServicio().getTitSer() : null)
                // NUEVO: Nombre del Alumno
                .nombreAlumno(nombreAlumno)
                .build();
    }
}