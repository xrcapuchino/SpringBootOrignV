package org.example.demo.controler;

import lombok.RequiredArgsConstructor;
import org.example.demo.dto.MensajeDto;
import org.example.demo.dto.UsuarioDto;
import org.example.demo.model.Mensaje;
import org.example.demo.model.Usuario;
import org.example.demo.service.impl.MensajeServiceImpl;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/Saber_Share/api/mensaje")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MensajeControler {

    private final MensajeServiceImpl service;

    // Enviar mensaje
    @PostMapping
    public ResponseEntity<MensajeDto> enviar(@RequestBody MensajeDto dto) {
        // Validar que vengan los usuarios
        if (dto.getRemitente() == null || dto.getDestinatario() == null) {
            return ResponseEntity.badRequest().build();
        }

        // Construir Entidad segura usando solo los IDs
        Mensaje mensaje = Mensaje.builder()
                .contenido(dto.getContenido())
                .fechaEnvio(LocalDateTime.now())
                .remitente(Usuario.builder().idUsuario(dto.getRemitente().getIdUsuario()).build())
                .destinatario(Usuario.builder().idUsuario(dto.getDestinatario().getIdUsuario()).build())
                .build();

        Mensaje guardado = service.enviar(mensaje);

        return ResponseEntity.ok(toDto(guardado));
    }

    // Ver chat con una persona específica
    @GetMapping("/chat")
    public ResponseEntity<List<MensajeDto>> verConversacion(@RequestParam int u1, @RequestParam int u2) {
        List<Mensaje> conversacion = service.obtenerConversacion(u1, u2);

        List<MensajeDto> dtos = conversacion.stream()
                .map(this::toDto)
                .collect(Collectors.toList());

        return ResponseEntity.ok(dtos);
    }

    // Ver mis chats recientes (Inbox)
    @GetMapping("/bandeja/{miId}")
    public ResponseEntity<List<MensajeDto>> verBandeja(@PathVariable int miId) {
        List<Mensaje> bandeja = service.obtenerBandeja(miId);

        List<MensajeDto> dtos = bandeja.stream()
                .map(this::toDto)
                .collect(Collectors.toList());

        return ResponseEntity.ok(dtos);
    }

    // Método auxiliar para convertir Entidad -> DTO
    private MensajeDto toDto(Mensaje m) {
        return MensajeDto.builder()
                .idMensaje(m.getIdMensaje())
                .contenido(m.getContenido())
                .fechaEnvio(m.getFechaEnvio() != null ? m.getFechaEnvio().toString() : null)
                .remitente(toUsuarioDto(m.getRemitente()))
                .destinatario(toUsuarioDto(m.getDestinatario()))
                .build();
    }

    // Método auxiliar para usuario
    private UsuarioDto toUsuarioDto(Usuario u) {
        if (u == null) return null;
        return UsuarioDto.builder()
                .idUsuario(u.getIdUsuario())
                .nombre(u.getNomUsu())
                .apellido(u.getApeUsu())
                .user(u.getUsuUsu()) // <--- CORREGIDO: getUsuUsu() en lugar de getUser()
                .build();
    }
}