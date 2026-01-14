package org.example.demo.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.demo.model.Mensaje;
import org.example.demo.repository.MensajeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Date;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class MensajeServiceImpl { // Puedes implementar una interfaz si la tienes

    private final MensajeRepository repo;

    public Mensaje enviar(Mensaje m) {
        m.setFecha(new Date()); // Asignar fecha actual al enviar
        return repo.save(m);
    }

    @Transactional(readOnly = true)
    public List<Mensaje> obtenerConversacion(Integer user1, Integer user2) {
        return repo.findChatHistory(user1, user2);
    }

    @Transactional(readOnly = true)
    public List<Mensaje> obtenerBandeja(Integer miId) {
        // Lógica simple: devuelve todos los mensajes donde participo
        // (En el frontend filtraremos para mostrar solo el último por usuario)
        return repo.findRecentChats(miId);
    }
}