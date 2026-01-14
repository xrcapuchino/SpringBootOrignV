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

    // 1. LISTAR TODOS (Corregido: convierte entidad a DTO)
    @GetMapping("/historial")
    public ResponseEntity<List<HistorialDto>> list() {
        List<Historial> entities = historialService.getAll(); // Obtenemos Entidades

        List<HistorialDto> dtos = entities.stream()
                .map(this::toDto) // Convertimos a DTOs
                .collect(Collectors.toList());

        return ResponseEntity.ok(dtos);
    }

    // 2. OBTENER POR ID (Corregido)
    @GetMapping("/historial/{id}")
    public ResponseEntity<HistorialDto> getById(@PathVariable Integer id) {
        Historial entidad = historialService.getById(id); // Obtenemos Entidad

        if (entidad == null) return ResponseEntity.notFound().build();

        return ResponseEntity.ok(toDto(entidad)); // Convertimos a DTO
    }

    // 3. OBTENER POR CURSO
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

    // 4. OBTENER POR USUARIO (Corregido: Usa el método nuevo de la interfaz)
    @GetMapping("/historial/usuario/{usuarioId}")
    public ResponseEntity<List<HistorialDto>> getByUsuario(@PathVariable Integer usuarioId) {
        // Llamamos al método que definimos en la Interfaz
        List<Historial> lista = historialService.getByUsuario(usuarioId);

        if (lista == null || lista.isEmpty()) {
            // Opcional: devolver lista vacía en vez de 404 si el usuario existe pero no ha comprado nada
            // return ResponseEntity.ok(List.of());
            return ResponseEntity.notFound().build();
        }

        List<HistorialDto> dtos = lista.stream()
                .map(this::toDto)
                .collect(Collectors.toList());

        return ResponseEntity.ok(dtos);
    }

    // 5. GUARDAR (COMPRAR)
    @PostMapping("/historial")
    public ResponseEntity<HistorialDto> save(@RequestBody HistorialDto dto) {
        // Validación básica
        if (dto.getUsuario_idUsuario() == null && dto.getUsuarioId() == null) {
            return ResponseEntity.badRequest().body(null);
        }

        // Soporte para ambos nombres de variable por si acaso (usuarioId o Usuario_idUsuario)
        Integer idUser = dto.getUsuarioId() != null ? dto.getUsuarioId() : dto.getUsuario_idUsuario();

        Historial entidad = Historial.builder()
                // Parseo seguro de fecha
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

    // --- CONVERTIDOR ---
    private HistorialDto toDto(Historial h) {
        return HistorialDto.builder()
                .idHistorial(h.getIdHistorial())
                .fechapago(h.getFechapago() != null ? h.getFechapago().toString() : null)
                .pago(h.getPago())
                .usuario_idUsuario(h.getUsuario() != null ? h.getUsuario().getIdUsuario() : null)
                .usuarioId(h.getUsuario() != null ? h.getUsuario().getIdUsuario() : null) // Llenamos ambos por compatibilidad
                .servicioId(h.getServicio() != null ? h.getServicio().getIdServicios() : null)
                .cursoId(h.getCurso() != null ? h.getCurso().getIdCurso() : null)

                // ¡IMPORTANTE! Enviamos los Títulos para que Android los muestre en la lista
                .tituloCurso(h.getCurso() != null ? h.getCurso().getTitCur() : null)
                .tituloServicio(h.getServicio() != null ? h.getServicio().getTitSer() : null)
                .build();
    }
}