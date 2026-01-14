package org.example.demo.controler;

import lombok.RequiredArgsConstructor;
import org.example.demo.model.Mensaje;
import org.example.demo.service.impl.MensajeServiceImpl;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/mensaje")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MensajeControler {

    private final MensajeServiceImpl service;

    // Enviar mensaje
    @PostMapping
    public Mensaje enviar(@RequestBody Mensaje mensaje) {
        return service.enviar(mensaje);
    }

    // Ver chat con una persona específica
    @GetMapping("/chat")
    public List<Mensaje> verConversacion(@RequestParam int u1, @RequestParam int u2) {
        return service.obtenerConversacion(u1, u2);
    }

    // Ver mis chats recientes (Inbox)
    @GetMapping("/bandeja/{miId}")
    public List<Mensaje> verBandeja(@PathVariable int miId) {
        return service.obtenerBandeja(miId);
    }
}